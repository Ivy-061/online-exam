// ============================================================
// 假数据 —— 当后端没启动时，前端用这些数据演示效果
// 结构和后端真实接口返回保持一致
// ============================================================
const MOCK = {
  // 账号: t001 教师, s001 学生, 密码都是 123456
  accounts: [
    { id: 1, username: 't001', password: '123456', role: 'teacher' },
    { id: 2, username: 't002', password: '123456', role: 'teacher' },
    { id: 3, username: 's001', password: '123456', role: 'student' },
    { id: 4, username: 's002', password: '123456', role: 'student' },
  ],
  teachers: [
    { id: 1, accountId: 1, name: '张老师', gender: '男', phone: '13800000001', teacherNo: 'T2021001', college: '计算机学院' },
    { id: 2, accountId: 2, name: '李老师', gender: '女', phone: '13800000002', teacherNo: 'T2021002', college: '软件学院' },
  ],
  students: [
    { id: 1, accountId: 3, name: '王小明', gender: '男', phone: '13900000001', studentNo: '20210001', college: '计算机学院' },
    { id: 2, accountId: 4, name: '赵小红', gender: '女', phone: '13900000002', studentNo: '20210002', college: '软件学院' },
  ],
  courses: [
    { id: 1, name: 'Java程序设计', teacherId: 1 },
    { id: 2, name: '数据结构', teacherId: 1 },
    { id: 3, name: '数据库原理', teacherId: 2 },
  ],
  studentCourses: [
    { id: 1, studentId: 1, courseId: 1 },
    { id: 2, studentId: 1, courseId: 2 },
    { id: 3, studentId: 2, courseId: 2 },
    { id: 4, studentId: 2, courseId: 3 },
  ],
  questions: [
    { id: 1, courseId: 1, type: 'single',   title: 'Java中用于定义类的关键字是？', options: '{"A":"class","B":"interface","C":"struct","D":"enum"}', answer: 'A',     score: 20 },
    { id: 2, courseId: 1, type: 'multiple', title: '以下哪些是Java的基本数据类型？', options: '{"A":"int","B":"String","C":"boolean","D":"double"}', answer: 'A,C,D', score: 30 },
    { id: 3, courseId: 1, type: 'judge',    title: 'Java是一门面向对象的编程语言。', options: '{"A":"正确","B":"错误"}', answer: 'A', score: 20 },
    { id: 4, courseId: 2, type: 'single',   title: '下列哪种数据结构是先进先出(FIFO)？', options: '{"A":"栈","B":"队列","C":"树","D":"图"}', answer: 'B', score: 25 },
    { id: 5, courseId: 2, type: 'judge',    title: '栈的特点是先进后出。', options: '{"A":"正确","B":"错误"}', answer: 'A', score: 25 },
    { id: 6, courseId: 3, type: 'single',   title: 'SQL中用于查询数据的关键字是？', options: '{"A":"SELECT","B":"INSERT","C":"UPDATE","D":"DELETE"}', answer: 'A', score: 25 },
    { id: 7, courseId: 3, type: 'multiple', title: '下列哪些属于关系型数据库？', options: '{"A":"MySQL","B":"Redis","C":"Oracle","D":"MongoDB"}', answer: 'A,C', score: 30 },
  ],
  examRecords: [
    { id: 1, studentId: 1, courseId: 1, studentAnswers: '{"1":"A","2":"A,C","3":"A"}',   score: 70, examTime: '2026-11-20 10:00:00' },
    { id: 2, studentId: 1, courseId: 1, studentAnswers: '{"1":"A","2":"A,C,D","3":"B"}', score: 70, examTime: '2026-11-25 14:00:00' },
    { id: 3, studentId: 2, courseId: 2, studentAnswers: '{"4":"B","5":"A"}',             score: 50, examTime: '2026-11-22 09:00:00' },
  ],
  _qid: 8,
  _rid: 4,
};

// 工具：把选项字符串解析成对象
function parseOptions(optStr) {
  try { return JSON.parse(optStr); } catch (e) { return {}; }
}
// 工具：比较答案（多选时忽略顺序）
function sameAnswer(a, b) {
  if (!a && !b) return true;
  if (!a || !b) return false;
  const sa = a.split(',').map(s => s.trim()).sort().join(',');
  const sb = b.split(',').map(s => s.trim()).sort().join(',');
  return sa === sb;
}