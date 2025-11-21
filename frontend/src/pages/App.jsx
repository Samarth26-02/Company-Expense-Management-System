import React, { useState } from 'react'
import { Routes, Route, Link, Navigate } from 'react-router-dom'
import Dashboard from './Dashboard'
import Expenses from './Expenses'
import Admin from './Admin'

export default function App() {
	return (
		<div className="min-vh-100 bg-light">
			<nav className="navbar navbar-expand-lg navbar-dark bg-primary">
				<div className="container">
					<Link className="navbar-brand" to="/">Company Expense</Link>
					<div className="navbar-nav">
						<Link className="nav-link" to="/">Dashboard</Link>
						<Link className="nav-link" to="/expenses">Expenses</Link>
						<Link className="nav-link" to="/admin">Admin</Link>
					</div>
				</div>
			</nav>
			<main className="container mt-4">
				<Routes>
					<Route path="/" element={<Dashboard />} />
					<Route path="/expenses" element={<Expenses />} />
					<Route path="/admin" element={<Admin />} />
					<Route path="*" element={<Navigate to="/" replace />} />
				</Routes>
			</main>
		</div>
	)
}


