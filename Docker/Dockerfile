FROM gradle:9.4.1-jdk17
USER root

#FAKE OR STUB to switch between modes (STUB is default one)
ENV MODE=STUB
#true or false flags
ENV REQUIRE_ACC=false
ENV EMPTY_DIR_NLST_ERROR=false

EXPOSE 21 8821

RUN mkdir /opt/ftpStub
COPY MockFtpServer-3.3.0-talend.jar /opt/ftpStub/
CMD java -DMODE=$MODE -jar /opt/ftpStub/MockFtpServer-3.3.0-talend.jar
