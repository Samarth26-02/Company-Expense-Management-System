import React from 'react'

export function useToasts() {
	const [toasts, setToasts] = React.useState([])
	const add = (text, type = 'info') => {
		const id = Math.random().toString(36).slice(2)
		setToasts(ts => [...ts, { id, text, type }])
		setTimeout(() => remove(id), 3000)
	}
	const remove = (id) => setToasts(ts => ts.filter(t => t.id !== id))
	return { toasts, add, remove }
}

export function Toasts({ toasts }) {
	return (
		<div style={{ position: 'fixed', right: 16, bottom: 16, display: 'grid', gap: 8 }}>
			{toasts.map(t => (
				<div key={t.id} style={{ background: t.type === 'error' ? '#fee2e2' : '#e0f2fe', color: '#0f172a', padding: '8px 12px', borderRadius: 6, boxShadow: '0 2px 8px rgba(0,0,0,0.15)' }}>
					{t.text}
				</div>
			))}
		</div>
	)
}


