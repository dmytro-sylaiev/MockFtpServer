package org.mockftpserver.env;


public final class DeclaredEnvVariables {
    /**
     * Can be `FAKE` or `STUB` to switch between 2 modes
     */
    public static final String MODE_KEY = "MODE";

    /**
     * Boolean flag
     * When set to true, ACCT command is required after the login
     */
    public static final String REQUIRE_ACC = "REQUIRE_ACC";

    /**
     * Boolean flag
     * When set to true, NLST command on empty dir for FAKE mode returns 550 No files found
     */
    public static final String RETURN_ERROR_CODE_ON_NLST_EMPTY_DIR = "EMPTY_DIR_NLST_ERROR";

    /**
     * Passive mode data port or port range, e.g. `8821` or `8821-8830`.
     * Defaults to 8821 if not set
     */
    public static final String PASSIVE_PORTS = "PASSIVE_PORTS";

    private DeclaredEnvVariables() {}
}
