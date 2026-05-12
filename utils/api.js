const BASE_URL = 'http://localhost:8080/api'

export async function loginReq(username, password) {
  const res = await uni.request({
    url: `${BASE_URL}/user/login`,
    method: 'POST',
    data: { username, password }
  })
  return res.data
}

export async function getUserList() {
  const res = await uni.request({
    url: `${BASE_URL}/user/list`,
    method: 'GET'
  })
  return res.data
}

export async function getUserById(id) {
  const res = await uni.request({
    url: `${BASE_URL}/user/${id}`,
    method: 'GET'
  })
  return res.data
}

export async function addUser(user) {
  const res = await uni.request({
    url: `${BASE_URL}/user/add`,
    method: 'POST',
    data: user
  })
  return res.data
}

export async function updateUser(id, user) {
  const res = await uni.request({
    url: `${BASE_URL}/user/${id}`,
    method: 'PUT',
    data: user
  })
  return res.data
}

export async function deleteUser(id) {
  const res = await uni.request({
    url: `${BASE_URL}/user/${id}`,
    method: 'DELETE'
  })
  return res.data
}

export async function changePassword(id, oldPassword, newPassword) {
  const res = await uni.request({
    url: `${BASE_URL}/user/${id}/password`,
    method: 'PUT',
    data: { oldPassword, newPassword }
  })
  return res.data
}

export async function getNotice() {
  const res = await uni.request({
    url: `${BASE_URL}/notice/list`,
    method: 'GET'
  })
  return res.data
}

export async function addNotice(notice) {
  const res = await uni.request({
    url: `${BASE_URL}/notice/add`,
    method: 'POST',
    data: notice
  })
  return res.data
}

export async function deleteNotice(id) {
  const res = await uni.request({
    url: `${BASE_URL}/notice/${id}`,
    method: 'DELETE'
  })
  return res.data
}

export async function getApproval() {
  const res = await uni.request({
    url: `${BASE_URL}/approval/list`,
    method: 'GET'
  })
  return res.data
}

export async function getApprovalByUser(userId) {
  const res = await uni.request({
    url: `${BASE_URL}/approval/user/${userId}`,
    method: 'GET'
  })
  return res.data
}

export async function addApproval(approval) {
  const res = await uni.request({
    url: `${BASE_URL}/approval/add`,
    method: 'POST',
    data: approval
  })
  return res.data
}

export async function updateApprovalStatus(id, status) {
  const res = await uni.request({
    url: `${BASE_URL}/approval/${id}/status`,
    method: 'PUT',
    data: { status }
  })
  return res.data
}

export async function deleteApproval(id) {
  const res = await uni.request({
    url: `${BASE_URL}/approval/${id}`,
    method: 'DELETE'
  })
  return res.data
}
