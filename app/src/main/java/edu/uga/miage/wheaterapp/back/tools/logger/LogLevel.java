package edu.uga.miage.wheaterapp.back.tools.logger;

public enum LogLevel {
	INFO("INFO"),
	ERROR("ERROR"),
	WARNING("WARNING");
	
	private String code;
	
	LogLevel(String code){this.code = code;}
	
	public String getCode() {return code;}

	public static LogLevel getLogLevel(String code){
		LogLevel result = null;
		for(LogLevel level: LogLevel.values()){
			if(code.equals(level.getCode())){ result = level; }
		}
		return result;
	}

	public boolean equals(LogLevel level){ return code == level.getCode(); }
}
