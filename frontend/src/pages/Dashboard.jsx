import React, { useEffect, useState } from 'react'
import { api } from '../services/api'

export default function Dashboard() {
	const [byMonth, setByMonth] = useState([])
	const [byCategory, setByCategory] = useState([])
	const [byDept, setByDept] = useState([])

	useEffect(() => {
		const year = new Date().getFullYear()
		api.byMonth(year).then((m) => setByMonth(Object.entries(m).map(([k, v]) => ({ name: k, value: v }))))
		const start = new Date(); start.setMonth(start.getMonth() - 6); const s = start.toISOString().slice(0,10); const e = new Date().toISOString().slice(0,10)
		api.byCategory(s, e).then((c) => setByCategory(Object.entries(c).map(([k, v]) => ({ name: k, value: v }))))
		api.byDepartment(s, e).then((d) => setByDept(Object.entries(d).map(([k, v]) => ({ name: k, value: v }))))
	}, [])

	return (
		<div>
			<h2>Analytics Dashboard</h2>
			<div className="row">
				<div className="col-md-6 mb-4">
					<div className="card">
						<div className="card-header">
							<h5>Monthly Expenses</h5>
						</div>
						<div className="card-body">
							<table className="table table-striped">
								<thead>
									<tr>
										<th>Month</th>
										<th>Amount</th>
									</tr>
								</thead>
								<tbody>
									{byMonth.map((item, i) => (
										<tr key={i}>
											<td>{item.name}</td>
											<td>${item.value}</td>
										</tr>
									))}
								</tbody>
							</table>
						</div>
					</div>
				</div>
				<div className="col-md-6 mb-4">
					<div className="card">
						<div className="card-header">
							<h5>Expenses by Category</h5>
						</div>
						<div className="card-body">
							<table className="table table-striped">
								<thead>
									<tr>
										<th>Category</th>
										<th>Amount</th>
									</tr>
								</thead>
								<tbody>
									{byCategory.map((item, i) => (
										<tr key={i}>
											<td>{item.name}</td>
											<td>${item.value}</td>
										</tr>
									))}
								</tbody>
							</table>
						</div>
					</div>
				</div>
				<div className="col-md-6 mb-4">
					<div className="card">
						<div className="card-header">
							<h5>Expenses by Department</h5>
						</div>
						<div className="card-body">
							<table className="table table-striped">
								<thead>
									<tr>
										<th>Department</th>
										<th>Amount</th>
									</tr>
								</thead>
								<tbody>
									{byDept.map((item, i) => (
										<tr key={i}>
											<td>{item.name}</td>
											<td>${item.value}</td>
										</tr>
									))}
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</div>
		</div>
	)
}


