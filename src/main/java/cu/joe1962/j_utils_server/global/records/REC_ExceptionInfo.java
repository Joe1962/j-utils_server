/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_utils_server.global.records;

/**
 *
 * @author joe1962
 */
public record REC_ExceptionInfo(
	String filename,
	String className,
	String methodName,
	int lineNumber,
	String localeMesg
) {}

