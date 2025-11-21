const BASE = 'http://localhost:8080'

let headerProvider = () => ({})
export function setAuthHeaderProvider(fn) { headerProvider = fn }

async function request(path, options = {}) {
	const res = await fetch(BASE + path, {
		credentials: 'include',
		headers: { 'Content-Type': 'application/json', ...headerProvider(), ...(options.headers || {}) },
		...options,
	})
	if (!res.ok) throw new Error(await res.text())
	return res.headers.get('content-type')?.includes('application/json') ? res.json() : res.text()
}

export const api = {
	login: (email, password) => request('/api/auth/login', { method: 'POST', body: JSON.stringify({ email, password }) }),
	register: (payload) => request('/api/auth/register', { method: 'POST', body: JSON.stringify(payload) }),
	listExpenses: (params = {}) => {
		const q = new URLSearchParams(params).toString()
		return request('/api/expenses' + (q ? `?${q}` : ''))
	},
	createExpense: (payload) => request('/api/expenses', { method: 'POST', body: JSON.stringify(payload) }),
	updateExpense: (payload) => request('/api/expenses', { method: 'PUT', body: JSON.stringify(payload) }),
	deleteExpense: (id) => request('/api/expenses?id=' + id, { method: 'DELETE' }),
	byCategory: (start, end) => request(`/api/analytics/by-category?start=${start}&end=${end}`),
	byDepartment: (start, end) => request(`/api/analytics/by-department?start=${start}&end=${end}`),
	byMonth: (year) => request(`/api/analytics/by-month?year=${year}`),
	adminUsers: () => request('/api/admin/users'),
	adminDepartments: () => request('/api/admin/departments'),
	adminCreateDepartment: (payload) => request('/api/admin/department', { method: 'POST', body: JSON.stringify(payload) }),
	adminUpdateDepartment: (payload) => request('/api/admin/department', { method: 'PUT', body: JSON.stringify(payload) }),
}


