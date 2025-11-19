package br.dev.gvitorguimaraes.jerrymouse.core.http;

import java.io.IOException;
import java.io.OutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JerryHttpResponse {
	private static final String ENDL = "\r\n";
	private String date;
	private StatusHttp status;
	private String contentType;
	private byte[] content;
	
	private JerryHttpResponse(Builder builder) {
		this.date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
		this.status = builder.status;
		this.contentType = builder.contentType;
		this.content = builder.content;
	}
	
	public static class Builder {
		private StatusHttp status;
		private String contentType;
		private byte[] content;
		
		public Builder() {
		}
		
		public Builder statusCode(StatusHttp status) {
			this.status = status;
			return this;
		}
		
		public Builder contentType(String contentType) {
			this.contentType = contentType;
			return this;
		}
		
		public Builder content(String content) {
			if (content != null) {
				this.content = content.getBytes();
			}
			return this;
		}
		
		public Builder content(byte[] content) {
			this.content = content;
			return this;
		}
		
		public JerryHttpResponse build() {
			return new JerryHttpResponse(this);
		}
	}

	public StatusHttp getStatusCode() {
		return status;
	}

	public String getContentType() {
		return contentType;
	}

	public byte[] getContent() {
		return content;
	}

//	private String objectToFormatedString(Object object) {
//		if (object instanceof String) {
//			return (String)object;
//		}
//		return object != null ? object.toString() : null;
//	}
	
	public void buildOutputStream(OutputStream outputStream) {
		try {
			
			outputStream.write( ("HTTP/1.1 "+status.getCode()+" "+status.getDescription()+ENDL).getBytes() );
			outputStream.write( ("Date:"+date+ENDL).getBytes() );
			
			if (contentType != null && !contentType.isBlank()) {
				outputStream.write( ("Content-Type:"+contentType+ENDL).getBytes() );
			}
			
			if (content != null && content.length > 0) {
				outputStream.write( ("Content-Length:"+content.length+ENDL).getBytes());
				outputStream.write( (ENDL).getBytes() );
				outputStream.write( content );
			}
			
			outputStream.write( (ENDL+ENDL).getBytes() );
		} catch(IOException ex) {
			ex.printStackTrace();
		}
	}

	@Override
	public String toString() {
		return "Response [date=" + date + ", status=" + status + ", contentType=" + contentType + "]";
	}
	
}
