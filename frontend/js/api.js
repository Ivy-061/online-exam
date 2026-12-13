// ============================================================
// 接口封装层
// USE_MOCK = true  : 使用 mock.js 的假数据（后端没启动时，双击即可看效果）
// USE_MOCK = false : 调用后端真实接口 http://localhost:8080
// 启动时会自动探测后端是否在线，在线则自动切到真实接口
// ============================================================
const API_BASE = '/api';
let USE_MOCK = true;

function updateModeBanner() {
  const el = document.getElementById('modeBanner');
  if (el) {
    el.style.display = 'none';
    el.textContent = USE_MOCK ? '当前为【演示数据模式】，启动后端后将自动切换为真实接口' : '当前为【真实接口模式】';
  }
}

// 后端健康探测：api.js 加载时立即开始，所有接口调用前都会等待它完成。
// 这样可避免"页面初始化数据请求抢先于探测完成"，导致误走 mock 数据的竞态问题。
const _ready = (async () => {
  try {
    const res = await fetch(API_BASE + '/ping', { method: 'GET' });
    if (res.ok) USE_MOCK = false;
  } catch (e) { /* 连不上，保持 mock */ }
  updateModeBanner();
})();

// 统一请求真实后端
async function http(url, options = {}) {
  const res = await fetch(API_BASE + url, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  });
  const json = await res.json();
  if (json.code !== 200) throw new Error(json.message || '请求失败');
  return json.data;
}

// ============= 接口列表（mock 与真实两套实现，签名一致） =============

const API = {
  // ---- 登录 ----
  async login(username, password) {
    if (USE_MOCK) {
      const acc = MOCK.accounts.find(a => a.username === username && a.password === password);
      if (!acc) throw new Error('用户名或密码错误');
      const name = acc.role === 'teacher'
        ? (MOCK.teachers.find(t => t.accountId === acc.id) || {}).name
        : (MOCK.students.find(s => s.accountId === acc.id) || {}).name;
      const userId = acc.role === 'teacher'
        ? (MOCK.teachers.find(t => t.accountId === acc.id) || {}).id
        : (MOCK.students.find(s => s.accountId === acc.id) || {}).id;
      return { accountId: acc.id, role: acc.role, name, userId };
    }
    return http('/login', { method: 'POST', body: JSON.stringify({ username, password }) });
  },

  // ---- 教师：个人信息 ----
  async getTeacherByAccount(accountId) {
    if (USE_MOCK) return MOCK.teachers.find(t => t.accountId === accountId);
    return http(`/teacher/account/${accountId}`);
  },
  async updateTeacher(teacher) {
    if (USE_MOCK) {
      const t = MOCK.teachers.find(t => t.id === teacher.id);
      if (t) Object.assign(t, teacher);
      return true;
    }
    return http('/teacher', { method: 'PUT', body: JSON.stringify(teacher) });
  },
  async getCoursesByTeacher(teacherId) {
    if (USE_MOCK) return MOCK.courses.filter(c => c.teacherId === teacherId);
    return http(`/teacher/${teacherId}/courses`);
  },

  // ---- 题目管理 ----
  async getQuestionsByCourse(courseId) {
    if (USE_MOCK) return MOCK.questions.filter(q => q.courseId === courseId);
    return http(`/course/${courseId}/questions`);
  },
  async addQuestion(q) {
    if (USE_MOCK) { q.id = MOCK._qid++; MOCK.questions.push(q); return q; }
    return http('/question', { method: 'POST', body: JSON.stringify(q) });
  },
  async updateQuestion(q) {
    if (USE_MOCK) {
      const i = MOCK.questions.findIndex(x => x.id === q.id);
      if (i > -1) MOCK.questions[i] = q;
      return true;
    }
    return http('/question', { method: 'PUT', body: JSON.stringify(q) });
  },
  async deleteQuestion(id) {
    if (USE_MOCK) {
      MOCK.questions = MOCK.questions.filter(q => q.id !== id);
      return true;
    }
    return http(`/question/${id}`, { method: 'DELETE' });
  },

  // ---- 教师：考试情况 ----
  async getAllExamRecords(teacherId) {
    if (USE_MOCK) {
      // 只取当前教师所授课程的考试记录
      const myCourseIds = MOCK.courses.filter(c => c.teacherId === teacherId).map(c => c.id);
      return MOCK.examRecords.filter(r => myCourseIds.includes(r.courseId)).map(r => {
        const s = MOCK.students.find(s => s.id === r.studentId);
        const c = MOCK.courses.find(c => c.id === r.courseId);
        return { ...r, studentName: s ? s.name : '', studentNo: s ? s.studentNo : '', courseName: c ? c.name : '' };
      });
    }
    return http(`/teacher/exam-records?teacherId=${teacherId}`);
  },
  async getExamHistory(studentId, courseId) {
    if (USE_MOCK) {
      return MOCK.examRecords.filter(r => r.studentId === studentId && r.courseId === courseId);
    }
    return http(`/teacher/exam-records/student/${studentId}?courseId=${courseId}`);
  },

  // ---- 学生：个人信息 ----
  async getStudentByAccount(accountId) {
    if (USE_MOCK) return MOCK.students.find(s => s.accountId === accountId);
    return http(`/student/account/${accountId}`);
  },
  async updateStudent(student) {
    if (USE_MOCK) {
      const s = MOCK.students.find(s => s.id === student.id);
      if (s) Object.assign(s, student);
      return true;
    }
    return http('/student', { method: 'PUT', body: JSON.stringify(student) });
  },

  // ---- 学生：考试 ----
  // 选课列表，附带考试状态(是否考过、最新成绩)
  async getStudentCoursesWithStatus(studentId) {
    if (USE_MOCK) {
      const myIds = MOCK.studentCourses.filter(sc => sc.studentId === studentId).map(sc => sc.courseId);
      return MOCK.courses.filter(c => myIds.includes(c.id)).map(c => {
        const records = MOCK.examRecords.filter(r => r.studentId === studentId && r.courseId === c.id);
        const latest = records.length ? records[records.length - 1] : null;
        return { ...c, hasExam: records.length > 0, latestScore: latest ? latest.score : null };
      });
    }
    return http(`/student/${studentId}/courses`);
  },
  // 取考题（学生端，不含正确答案）
  async getExamQuestions(courseId) {
    if (USE_MOCK) {
      return MOCK.questions.filter(q => q.courseId === courseId).map(q => {
        const { answer, ...rest } = q; return rest;
      });
    }
    return http(`/course/${courseId}/exam-questions`);
  },
  // 提交试卷 → 服务端批改 → 返回成绩
  async submitExam(studentId, courseId, answers) {
    if (USE_MOCK) {
      const qs = MOCK.questions.filter(q => q.courseId === courseId);
      let score = 0;
      qs.forEach(q => { if (sameAnswer(answers[q.id], q.answer)) score += q.score; });
      const record = {
        id: MOCK._rid++, studentId, courseId,
        studentAnswers: JSON.stringify(answers), score,
        examTime: new Date().toLocaleString('zh-CN', { hour12: false }).replace(/\//g, '-'),
      };
      MOCK.examRecords.push(record);
      return { score, totalScore: qs.reduce((s, q) => s + q.score, 0) };
    }
    return http('/exam/submit', { method: 'POST', body: JSON.stringify({ studentId, courseId, answers }) });
  },
};

// 所有接口调用前先等待探测完成，确保 USE_MOCK 已是最终值，再决定走 mock 还是真实接口
const _apiImpl = { ...API };
for (const key of Object.keys(_apiImpl)) {
  API[key] = async (...args) => { await _ready; return _apiImpl[key](...args); };
}