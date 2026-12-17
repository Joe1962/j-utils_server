/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_utils_server.utils;

import cu.joe1962.j_utils_server.global.records.REC_ExceptionInfo;

/**
 *
 * @author joe1962
 */
public class SUB_UtilsExceptions {
	
	public static REC_ExceptionInfo getExceptionInfo(String fName, String cName, String mName, int lNum, String locMesg) {
		return new REC_ExceptionInfo(
			fName,
			cName,
			mName,
			lNum,
			locMesg
		);
	}

	// Custom exception for deprecated methods under migration:
	public static UnsupportedOperationException deprecated(String classDesc, String method) {
		return new UnsupportedOperationException(classDesc + "." + method + " is deprecated.");
	}

	public static IllegalArgumentException illegal(String classDesc, String method, String explanation) {
		return new  IllegalArgumentException(classDesc + method + "." + explanation);
	}

}
