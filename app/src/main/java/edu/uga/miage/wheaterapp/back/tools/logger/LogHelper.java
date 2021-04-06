package edu.uga.miage.wheaterapp.back.tools.logger;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import edu.uga.miage.wheaterapp.back.tools.DateTime;
import edu.uga.miage.wheaterapp.back.tools.support.FileHelper;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;

/**
 * This class allows to have log in the application under
 * different format
 * @author Avanzino Aurélien
 * @version 1.0
 */
public class LogHelper {
	/**If you want the log save in a file**/
	private static boolean logFile = false;
	/**If you want the log save in a table of database**/
	private static boolean logBdd = false;
	/**If you to separate the type of log (error, warning, ...)**/
	private static boolean multipleLogFile = false;
	/**Maximum capacity of the log file**/
	private static int fileSize = 10;
	/**Extension for the log file**/
	private static String extension = ".log";
	/**FilePath pour enregistrement des fichiers logs**/
	private static String filePath = null;
	/**Nom inscrit sur les fichiers de logs**/
	private static String fileName = "Logs";
	
	public static void initAll() { initLogFile(); initLogBdd(); }
	
	public static void initLogBdd() {setLogBdd(true); }
	
	public static void initLogFile() { setLogFile(true); }
	
	public static void initLogFile(boolean multipleLogFile) {
		initLogFile(); setMultipleLogFile(multipleLogFile);
	}
	
	public static void initLogFile(String filePath) {
		initLogFile(); setFilePath(filePath);
	}
	
	public static void initLogFile(boolean multipleLogFile, String filePath) {
		initLogFile(multipleLogFile); setFilePath(filePath);
	}
	
	public static void initLogFile(String extension, String filePath) {
		initLogFile(filePath); setExtension(extension);
	}
	
	public static void initLogFile(String extension, String filePath, String fileName) {
		initLogFile(filePath); setExtension(extension); setFileName(fileName);
	}
	
	public static void initLogFile(boolean multipleLogFile, String filePath, String fileName) {
		initLogFile(multipleLogFile, filePath); setFileName(fileName);
	}
	
	public static void initLogFile(boolean multipleLogFile, String extension, String filePath, String fileName) {
		setMultipleLogFile(multipleLogFile); initLogFile(extension, filePath, fileName);
	}
	
	private static final void write(String fileName, String seq) {
		try {
			String folderPath = FileHelper.createFolder(filePath, "logs");
			if(folderPath != null) {
				FileWriter pw = new FileWriter(folderPath+File.separatorChar+fileName+extension, true);
				pw.write(seq);pw.close();
			}
		}
		catch(IOException ioe) {ioe.printStackTrace();}
	}
	
	public static void Log(LogLevel level, CharSequence seq) { Log(level, seq, null); }
	
	public static void Log(LogLevel level, CharSequence seq, Exception e) {
		String errorMessage = e != null ? " => " + StringHelper.exceptionToString(e) : "";
		String message = DateTime.Now() +" - ["+ level.getCode() + "] : " + seq + errorMessage + "\n";
        System.out.print(message);
        if(logFile){ 
        	write(message, filePath + "_Debug"); 
        	if(multipleLogFile) {
            	switch(level) {
            		case INFO:write(message, filePath + "_Info");break;
            		case WARNING:write(message, filePath + "_Warning");break;
            		case ERROR:write(message, filePath + "_Error");break;
            		default:break;
            	}
            }
        }
        if(logBdd) {
        	//TODO
        }
	}
	
	public static void Log(LogLevel level, Exception e) { Log(level, null, e); }
	
	public static void Info(CharSequence seq) {Log(LogLevel.INFO, seq);}
	
	public static void Info(Exception e) { Log(LogLevel.INFO, e); }
	
	public static void Info(CharSequence seq, Exception e) { Log(LogLevel.INFO, seq, e); }
	
	public static void Warning(CharSequence seq) {Log(LogLevel.WARNING, seq);}
	
	public static void Warning(Exception e) {Log(LogLevel.WARNING, e);}
	
	public static void Warning(CharSequence seq, Exception e) {Log(LogLevel.WARNING, seq, e);}
	
	public static void Error(CharSequence seq) {Log(LogLevel.ERROR, seq);}
	
	public static void Error(Exception e) {Log(LogLevel.ERROR, e);}
	
	public static void Error(CharSequence seq, Exception e) {Log(LogLevel.ERROR, seq, e);}
	
	public static String getExtension() {return extension;}
	
	public static void setExtension(String extension) { LogHelper.extension = extension; }

	public static int getFileSize() { return fileSize; }

	public static void setFileSize(int fileSize) { LogHelper.fileSize = fileSize; }

	public static boolean isMultipleLogFile() { return multipleLogFile; }

	public static void setMultipleLogFile(boolean multipleLogFile) { LogHelper.multipleLogFile = multipleLogFile; }

	public static boolean isLogBdd() { return logBdd; }

	public static void setLogBdd(boolean logBdd) { LogHelper.logBdd = logBdd; }

	public static boolean isLogFile() { return logFile; }

	public static void setLogFile(boolean logFile) { LogHelper.logFile = logFile; }

	public static String getFileName() { return fileName; }

	public static void setFileName(String fileName) { LogHelper.fileName = fileName; }

	public static String getFilePath() { return filePath; }

	public static void setFilePath(String filePath) { LogHelper.filePath = filePath; }
}
