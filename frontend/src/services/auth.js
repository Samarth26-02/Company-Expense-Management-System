import React from 'react'

const defaultAuth = { userId: null, role: null, setAuth: () => {}, clear: () => {} }
export const AuthContext = React.createContext(defaultAuth)

export function useAuthHeaders() {
	const { userId, role } = React.useContext(AuthContext)
	const headers = {}
	if (userId) headers['X-User-Id'] = String(userId)
	if (role) headers['X-Role'] = String(role)
	return headers
}


