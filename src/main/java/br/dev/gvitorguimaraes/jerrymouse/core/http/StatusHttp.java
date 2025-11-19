package br.dev.gvitorguimaraes.jerrymouse.core.http;

public enum StatusHttp {
	OK						(200, "OK"),
	BAD_REQUEST				(400, "Bad request"),
	NOT_FOUND				(404, "Not found"),
	FORBIDDEN				(403, "Forbidden"),
	UNAUTHORIZED			(401, "Unauthorized"),
	INTERNAL_SERVER_ERROR	(500, "Internal server error");

	private int code;
	private String description;
	
	StatusHttp(int code, String description) {
		this.code = code;
		this.description = description;
	}

	public int getCode() {
		return code;
	}

	public String getDescription() {
		return description;
	};
}
