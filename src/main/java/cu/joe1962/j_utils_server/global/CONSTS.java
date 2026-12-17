/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_utils_server.global;

/**
 *
 * @author joe1962
 */
public class CONSTS {
	
	public static final String NEW_LINE = System.getProperty("line.separator");
	public static final String FILE_SEPARATOR = System.getProperty("file.separator");
	public static final String PATH_SEPARATOR = System.getProperty("path.separator");
	public static final String FILE_ENCODING = System.getProperty("file.encoding");
	public static final String EMPTY_STRING = "";
	public static final String SPACE = " ";
	public static final String TAB = "\t";
	public static final String SINGLE_QUOTE = "'";
	public static final String PERIOD = ".";
	public static final String DOUBLE_QUOTE = "\"";

	// Time constants:
	public static final long MILLISECONDS_IN_DAY = 24 * 60 * 60 * 1000;

	// These are my own:
	public static final boolean PASSES = true;
	public static final boolean FAILS = false;

	// These are my own:
	public static final boolean SUCCESS = true;
	public static final boolean FAILURE = false;

	public static enum ACTIVEState {
		BOTH, ONLYACTIVE, ONLYINACTIVE, NONE
	}

}
