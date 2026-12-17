/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_utils_server.preferences;

import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

/**
 *
 * @author Joe1962
 */
public class SUB_SettingsHandler {

	public static boolean writeSettingForClass(TYP_Setting MySetting, Class<?> MyClass, boolean IsDebug) {
		Preferences MyPrefs;

		MyPrefs = Preferences.userNodeForPackage(MyClass).node(MySetting.getHeading());

		//echoln("SUB_SettingsHandler.writeSettingForClass: Calling class = " + MyClass.getName() + ", Heading = " + MySetting.getHeading() + ", Key = " + MySetting.getKey() + ", Value = " + MySetting.getValue(), IsDebug, false);

		MyPrefs.put(MySetting.getKey(), (String) MySetting.getValue());
		return true;
	}

	public static boolean writeSetting(TYP_Setting MySetting, String PathName, boolean IsDebug) {
		Preferences MyUserRoot;
		Preferences MyPrefs;

		MyUserRoot = Preferences.userRoot();
		MyPrefs = MyUserRoot.node(PathName + "/" + MySetting.getHeading());

		//echoln("SUB_SettingsHandler.writeSetting: " + PathName + "/" + MySetting.getHeading() + ", Key = " + MySetting.getKey() + ", Value = " + MySetting.getValue(), IsDebug, false);

		MyPrefs.put(MySetting.getKey(), (String) MySetting.getValue());
		return true;
	}

	public static void flushSetting(String PathName, boolean IsDebug) throws BackingStoreException {
		Preferences MyUserRoot;
		Preferences MyPrefs;

		MyUserRoot = Preferences.userRoot();
		MyPrefs = MyUserRoot.node(PathName);

		MyPrefs.sync();
	}

	public static String readSettingForClass(TYP_Setting MySetting, Class<?> MyClass, boolean IsDebug) {
		Preferences MyPrefs;

		MyPrefs = Preferences.userNodeForPackage(MyClass).node(MySetting.getHeading());
		String tmpStr = MyPrefs.get(MySetting.getKey(), (String) MySetting.getDefValue());

		//echoln("SUB_SettingsHandler.readSettingForClass: Calling class = " + MyClass.getName() + ", Heading = " + MySetting.getHeading() + ", Key = " + MySetting.getKey() + ", Value = " + tmpStr, IsDebug, false);

		return tmpStr;
	}

	public static String readSetting(TYP_Setting MySetting, String PathName, boolean IsDebug) {
		Preferences MyUserRoot;
		Preferences MyPrefs;

		MyUserRoot = Preferences.userRoot();
		MyPrefs = MyUserRoot.node(PathName + "/" + MySetting.getHeading());
		String tmpStr = MyPrefs.get(MySetting.getKey(), (String) MySetting.getDefValue());

		//echoln("SUB_SettingsHandler.readSetting: " + PathName + "/" + MySetting.getHeading() + ", Key = " + MySetting.getKey() + ", Value = " + tmpStr, IsDebug, false);

		return tmpStr;
	}

	public static boolean existsSettingForClass(TYP_Setting MySetting, Class<?> MyClass, boolean IsDebug) throws BackingStoreException {
		Preferences MyPrefs;

		MyPrefs = Preferences.userNodeForPackage(MyClass).node(MySetting.getHeading());

		//echoln("SUB_SettingsHandler.existsSetting: Calling class = " + MyClass.getName() + ", Heading = " + MySetting.getHeading() + ", Key = " + MySetting.getKey() + ", Value = " + MySetting.getValue(), IsDebug, false);

		return MyPrefs.nodeExists(MySetting.getKey());
	}

	public static boolean existsSetting(TYP_Setting MySetting, String PathName, boolean IsDebug) throws BackingStoreException {
		Preferences MyUserRoot;
		Preferences MyPrefs;

		MyUserRoot = Preferences.userRoot();
		MyPrefs = MyUserRoot.node(PathName + "/" + MySetting.getHeading());

		//echoln("SUB_SettingsHandler.existsSetting: " + PathName + "/" + MySetting.getHeading() +  ", Key = " + MySetting.getKey() +  ", Value = " + MySetting.getValue(), IsDebug, false);
		return MyPrefs.nodeExists(MySetting.getKey());
	}

	public static String[] getChildNodes(String PathName, boolean IsDebug) throws BackingStoreException {
		Preferences MyUserRoot;
		Preferences MyPrefs;

		MyUserRoot = Preferences.userRoot();
		MyPrefs = MyUserRoot.node(PathName);

		return MyPrefs.childrenNames();
	}

	public static void delNode(String PathName, boolean IsDebug) throws BackingStoreException {
		Preferences MyUserRoot;
		Preferences MyPrefs;

		MyUserRoot = Preferences.userRoot();
		MyPrefs = MyUserRoot.node(PathName);

		MyPrefs.removeNode();
		MyPrefs.flush();
	}

}
