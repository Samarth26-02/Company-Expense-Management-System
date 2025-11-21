import React, { useEffect, useState } from 'react'
import { api } from '../services/api'

export default function Admin() {
	const [users, setUsers] = useState([])
	const [departments, setDepartments] = useState([])
	const [message, setMessage] = useState('')

	useEffect(() => { load() }, [])

	function load() {
		Promise.all([api.adminUsers(), api.adminDepartments()])
			.then(([u, d]) => { setUsers(u); setDepartments(d) })
			.catch(() => setMessage('Failed to load admin data'))
	}

	function onCreateDept(e) {
		e.preventDefault()
		const form = new FormData(e.currentTarget)
		const payload = Object.fromEntries(form.entries())
		api.adminCreateDepartment(payload).then(() => { setMessage('Department created successfully'); e.currentTarget.reset(); load() }).catch(() => setMessage('Create failed'))
	}

	function onUpdateDept(e) {
		e.preventDefault()
		const form = new FormData(e.currentTarget)
		const payload = Object.fromEntries(form.entries())
		api.adminUpdateDepartment(payload).then(() => { setMessage('Department updated successfully'); load() }).catch(() => setMessage('Update failed'))
	}

	return (
		<div>
			<h2>Admin Panel</h2>
			
			{message && (
				<div className={`alert ${message.includes('successfully') ? 'alert-success' : 'alert-danger'}`}>
					{message}
				</div>
			)}

			<div className="card mb-4">
				<div className="card-header">
					<h5>Users</h5>
				</div>
				<div className="card-body">
					<table className="table table-striped">
						<thead>
							<tr>
								<th>ID</th>
								<th>Name</th>
								<th>Email</th>
								<th>Role</th>
								<th>Department</th>
							</tr>
						</thead>
						<tbody>
							{users.map(u => (
								<tr key={u.userId}>
									<td>{u.userId}</td>
									<td>{u.name}</td>
									<td>{u.email}</td>
									<td>{u.role}</td>
									<td>{u.departmentId}</td>
								</tr>
							))}
						</tbody>
					</table>
				</div>
			</div>

			<div className="card mb-4">
				<div className="card-header">
					<h5>Departments</h5>
				</div>
				<div className="card-body">
					<table className="table table-striped">
						<thead>
							<tr>
								<th>ID</th>
								<th>Name</th>
								<th>Budget</th>
							</tr>
						</thead>
						<tbody>
							{departments.map(d => (
								<tr key={d.deptId}>
									<td>{d.deptId}</td>
									<td>{d.name}</td>
									<td>${d.budget}</td>
								</tr>
							))}
						</tbody>
					</table>
				</div>
			</div>

			<div className="card mb-4">
				<div className="card-header">
					<h5>Create Department</h5>
				</div>
				<div className="card-body">
					<form onSubmit={onCreateDept} className="row g-3">
						<div className="col-md-6">
							<input className="form-control" name="name" placeholder="Department Name" required />
						</div>
						<div className="col-md-6">
							<input className="form-control" name="budget" type="number" step="0.01" placeholder="Budget" required />
						</div>
						<div className="col-12">
							<button type="submit" className="btn btn-success">Create Department</button>
						</div>
					</form>
				</div>
			</div>

			<div className="card">
				<div className="card-header">
					<h5>Update Department</h5>
				</div>
				<div className="card-body">
					<form onSubmit={onUpdateDept} className="row g-3">
						<div className="col-md-4">
							<input className="form-control" name="deptId" type="number" placeholder="Department ID" required />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="name" placeholder="Department Name" required />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="budget" type="number" step="0.01" placeholder="Budget" required />
						</div>
						<div className="col-12">
							<button type="submit" className="btn btn-primary">Update Department</button>
						</div>
					</form>
				</div>
			</div>
		</div>
	)
}


