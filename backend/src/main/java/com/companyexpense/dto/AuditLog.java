package com.companyexpense.dto;

import java.time.LocalDateTime;

public class AuditLog {
	private Long logId;
	private Long userId;
	private String action;
	private LocalDateTime timestamp;

	public Long getLogId() { return logId; }
	public void setLogId(Long logId) { this.logId = logId; }

	public Long getUserId() { return userId; }
	public void setUserId(Long userId) { this.userId = userId; }

	public String getAction() { return action; }
	public void setAction(String action) { this.action = action; }

	public LocalDateTime getTimestamp() { return timestamp; }
	public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}


