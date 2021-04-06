package edu.uga.miage.wheaterapp.back.tools.support;

import java.io.File;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;

public class FileHelper {

	public static String getRootPaht() {
		File f = null;
		try { f = new File(""); }
		catch (NullPointerException npe){ LogHelper.Error("Erreur de la recuperation du path !", npe); }
		return f != null ? f.getAbsolutePath() : null;
	}

	public static String createFolder(String path, String name) {
		String result = null;
		String directoryPath = path == null ? File.separatorChar + File.separatorChar + name : path + File.separatorChar + name;
		try{
			File Directory = new File(directoryPath);
			if(!Directory.exists()) {
				if(Directory.mkdirs()) {
					result = Directory.getPath();
				}
			}
			else { result = Directory.getPath(); }
		}
		catch (Exception e){ LogHelper.Error("Erreur lors de la création du dossier !", e); }
		return result;
	}
}
