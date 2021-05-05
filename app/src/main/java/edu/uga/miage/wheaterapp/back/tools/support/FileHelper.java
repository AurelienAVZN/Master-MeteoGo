package edu.uga.miage.wheaterapp.back.tools.support;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;

import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;

public class FileHelper {

	@Deprecated
	public static String getRootPath() {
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

	public static boolean serialize(String fileName, Object object, Context context){
		boolean result = false; FileOutputStream fOut = null; ObjectOutputStream oos = null;
		try{
			fOut = context.openFileOutput(fileName, Context.MODE_PRIVATE);
			oos = new ObjectOutputStream(fOut);
			oos.writeObject(object); result = true;
			oos.flush(); oos.close(); fOut.close();
		}
		catch (FileNotFoundException fne){ LogHelper.Error("Erreur lors de l'enregistrement des favoris", fne); }
		catch (IOException ioe){ LogHelper.Error("Erreur lors de l'ecritures favoris", ioe); ioe.printStackTrace();}
		return result;
	}

	public static Object deserialize(String filename, Context context){
		Object result = null;
		try{
			FileInputStream file = context.openFileInput(filename);
			ObjectInputStream ois = new ObjectInputStream(file);
			result = ois.readObject();
			ois.close();
		}
		catch (FileNotFoundException fnfe){ LogHelper.Error("Fichier non trouvé !", fnfe); }
		catch (StreamCorruptedException sce){ sce.printStackTrace(); }
		catch (IOException ioe){ ioe.printStackTrace(); }
		catch (ClassNotFoundException cnfe){ cnfe.printStackTrace();}
		return result;
	}
}
