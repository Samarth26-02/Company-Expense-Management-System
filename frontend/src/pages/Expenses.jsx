import React, { useEffect, useState } from 'react'
import { api } from '../services/api'

export default function Expenses() {
	const [data, setData] = useState([])
	const [q, setQ] = useState({ title: '', category: '', start: '', end: '', deptId: '', userId: '' })
	const [page, setPage] = useState(0)
	const pageSize = 10
	const [editing, setEditing] = useState(null)
	const [message, setMessage] = useState('')

	useEffect(() => { load() }, [page])

	function load() {
		api.listExpenses({ ...q, limit: pageSize, offset: page * pageSize }).then(setData).catch(() => setMessage('Failed to load expenses'))
	}

	function onSubmit(e) { e.preventDefault(); setPage(0); load() }

	function onCreate(e) {
		e.preventDefault()
		const form = new FormData(e.currentTarget)
		const payload = Object.fromEntries(form.entries())
		api.createExpense(payload).then(() => { setMessage('Expense created successfully'); e.currentTarget.reset(); load() }).catch(() => setMessage('Create failed'))
	}

	function onUpdate(e) {
		e.preventDefault()
		const form = new FormData(e.currentTarget)
		const payload = Object.fromEntries(form.entries())
		payload.expenseId = editing.expenseId
		api.updateExpense(payload).then(() => { setMessage('Expense updated successfully'); setEditing(null); load() }).catch(() => setMessage('Update failed'))
	}

	return (
		<div>
			<h2>Expenses Management</h2>
			
			{message && (
				<div className={`alert ${message.includes('successfully') ? 'alert-success' : 'alert-danger'}`}>
					{message}
				</div>
			)}

			<div className="card mb-4">
				<div className="card-header">
					<h5>Filter Expenses</h5>
				</div>
				<div className="card-body">
					<form onSubmit={onSubmit} className="row g-3">
						<div className="col-md-2">
							<input className="form-control" placeholder="Title" value={q.title} onChange={e => setQ({ ...q, title: e.target.value })} />
						</div>
						<div className="col-md-2">
							<input className="form-control" placeholder="Category" value={q.category} onChange={e => setQ({ ...q, category: e.target.value })} />
						</div>
						<div className="col-md-2">
							<input className="form-control" type="date" value={q.start} onChange={e => setQ({ ...q, start: e.target.value })} />
						</div>
						<div className="col-md-2">
							<input className="form-control" type="date" value={q.end} onChange={e => setQ({ ...q, end: e.target.value })} />
						</div>
						<div className="col-md-2">
							<input className="form-control" placeholder="Dept Id" value={q.deptId} onChange={e => setQ({ ...q, deptId: e.target.value })} />
						</div>
						<div className="col-md-2">
							<button type="submit" className="btn btn-primary">Filter</button>
						</div>
					</form>
				</div>
			</div>

			<div className="card mb-4">
				<div className="card-header">
					<h5>Expenses List</h5>
				</div>
				<div className="card-body">
					<table className="table table-striped">
						<thead>
							<tr>
								<th>Title</th>
								<th>Category</th>
								<th>Amount</th>
								<th>Date</th>
								<th>Dept</th>
								<th>Payment</th>
								<th>Actions</th>
							</tr>
						</thead>
						<tbody>
							{data.map(r => (
								<tr key={r.expenseId}>
									<td>{r.title}</td>
									<td>{r.category}</td>
									<td>${r.amount}</td>
									<td>{r.date}</td>
									<td>{r.deptId}</td>
									<td>{r.paymentMethod}</td>
									<td>
										<button className="btn btn-sm btn-warning me-2" onClick={() => setEditing(r)}>Edit</button>
										<button className="btn btn-sm btn-danger" onClick={() => api.deleteExpense(r.expenseId).then(() => { setMessage('Expense deleted successfully'); load() }).catch(() => setMessage('Delete failed'))}>Delete</button>
									</td>
								</tr>
							))}
						</tbody>
					</table>
					<div className="d-flex justify-content-between">
						<button className="btn btn-secondary" disabled={page === 0} onClick={() => setPage(p => Math.max(0, p - 1))}>Previous</button>
						<button className="btn btn-secondary" onClick={() => setPage(p => p + 1)}>Next</button>
					</div>
				</div>
			</div>

			<div className="card mb-4">
				<div className="card-header">
					<h5>Add New Expense</h5>
				</div>
				<div className="card-body">
					<form onSubmit={onCreate} className="row g-3">
						<div className="col-md-4">
							<input className="form-control" name="title" placeholder="Title" required />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="category" placeholder="Category" required />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="amount" type="number" step="0.01" placeholder="Amount" required />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="date" type="date" required />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="description" placeholder="Description" />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="userId" type="number" placeholder="User Id" />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="deptId" type="number" placeholder="Dept Id" />
						</div>
						<div className="col-md-4">
							<input className="form-control" name="paymentMethod" placeholder="Payment Method" />
						</div>
						<div className="col-12">
							<button type="submit" className="btn btn-success">Create Expense</button>
						</div>
					</form>
				</div>
			</div>

			{editing && (
				<div className="card">
					<div className="card-header">
						<h5>Edit Expense</h5>
					</div>
					<div className="card-body">
						<form onSubmit={onUpdate} className="row g-3">
							<div className="col-md-4">
								<input className="form-control" name="title" defaultValue={editing.title} placeholder="Title" required />
							</div>
							<div className="col-md-4">
								<input className="form-control" name="category" defaultValue={editing.category} placeholder="Category" required />
							</div>
							<div className="col-md-4">
								<input className="form-control" name="amount" type="number" step="0.01" defaultValue={editing.amount} placeholder="Amount" required />
							</div>
							<div className="col-md-4">
								<input className="form-control" name="date" type="date" defaultValue={editing.date} required />
							</div>
							<div className="col-md-4">
								<input className="form-control" name="description" defaultValue={editing.description} placeholder="Description" />
							</div>
							<div className="col-md-4">
								<input className="form-control" name="userId" type="number" defaultValue={editing.userId} placeholder="User Id" />
							</div>
							<div className="col-md-4">
								<input className="form-control" name="deptId" type="number" defaultValue={editing.deptId} placeholder="Dept Id" />
							</div>
							<div className="col-md-4">
								<input className="form-control" name="paymentMethod" defaultValue={editing.paymentMethod} placeholder="Payment Method" />
							</div>
							<div className="col-12">
								<button type="submit" className="btn btn-primary me-2">Save Changes</button>
								<button type="button" className="btn btn-secondary" onClick={() => setEditing(null)}>Cancel</button>
							</div>
						</form>
					</div>
				</div>
			)}
		</div>
	)
}


