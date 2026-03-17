const getters = {
  token: state => state.app.token,
  userInfo: state => state.app.userInfo,
  hospitalList: state => state.index.hospitalList,
  doctorList: state => state.index.doctorList,
  currentDepartmentId: state => state.index.currentDepartmentId,
  registrationList: state => state.index.registrationList,
  schedulingList: state => state.index.schedulingList
}

export default getters