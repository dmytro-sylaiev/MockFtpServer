package org.mockftpserver.entry;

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
        fakeFtpServer.start();
    }

    private static void startStubFTPServer() {
        StubFtpServer stubFtpServer = new StubFtpServer();
        stubFtpServer.start();
    }

}
