package org.mockftpserver.entry;

import org.mockftpserver.core.server.AbstractFtpServer;
import org.mockftpserver.env.DeclaredEnvVariables;
import org.mockftpserver.fake.FakeFtpServer;
import org.mockftpserver.fake.UserAccount;
import org.mockftpserver.fake.filesystem.DirectoryEntry;
import org.mockftpserver.fake.filesystem.FakeBSD44FileSystem;
import org.mockftpserver.fake.filesystem.FileEntry;
import org.mockftpserver.fake.filesystem.FileSystem;
import org.mockftpserver.fake.filesystem.UnixFakeFileSystem;
import org.mockftpserver.stub.StubFtpServer;

public class EntryPoint {

    public static void main(String[] args) {
        if ("FAKE".equals(System.getenv(DeclaredEnvVariables.MODE_KEY))) {
            startFakeFTPServer();
        } else {
            startStubFTPServer();
        }
    }

    private static void startFakeFTPServer() {
        FakeFtpServer fakeFtpServer = new FakeFtpServer();

        FileSystem fileSystem = new FakeBSD44FileSystem();
        fileSystem.add(new DirectoryEntry("/data"));
        fileSystem.add(new DirectoryEntry("/data/empty"));
        fileSystem.add(new FileEntry("/data/file1.txt", "abcdef 1234567890"));
        fakeFtpServer.setFileSystem(fileSystem);
        UserAccount userAccount = new UserAccount("joe", "joe123", "/");
        userAccount.setAccountRequiredForLogin(
                Boolean.parseBoolean(System.getenv(DeclaredEnvVariables.REQUIRE_ACC)));
        fakeFtpServer.addUserAccount(userAccount);
        configurePassivePorts(fakeFtpServer);
        fakeFtpServer.start();
    }

    private static void startStubFTPServer() {
        StubFtpServer stubFtpServer = new StubFtpServer();
        configurePassivePorts(stubFtpServer);
        stubFtpServer.start();
    }

    private static void configurePassivePorts(AbstractFtpServer server) {
        String passivePorts = System.getenv(DeclaredEnvVariables.PASSIVE_PORTS);
        if (passivePorts == null || passivePorts.trim().isEmpty()) {
            return;
        }
        try {
            String[] bounds = passivePorts.trim().split("-", -1);
            int min = Integer.parseInt(bounds[0].trim());
            int max = bounds.length == 1 ? min : Integer.parseInt(bounds[1].trim());
            if (bounds.length > 2) {
                throw new NumberFormatException(passivePorts);
            }
            server.setPassivePortRange(min, max);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid " + DeclaredEnvVariables.PASSIVE_PORTS
                    + " value [" + passivePorts + "]; expected a port or a range such as 8821-8830", e);
        }
    }

}
