package org.mockftpserver.fake.filesystem;

import java.util.List;

public class FakeBSD44FileSystem extends UnixFakeFileSystem {

    @Override
    public String getSystemName() {
        return "UNIX Type: L8 Version: BSD-44";
    }

    public FakeBSD44FileSystem() {
        super();
        this.setDirectoryListingFormatter(new DirectoryListingFormatterImpl());
    }
}
