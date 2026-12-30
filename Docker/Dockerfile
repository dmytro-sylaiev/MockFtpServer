FROM gradle:9.4.1-jdk17
USER root

#FAKE OR STUB to switch between modes (STUB is default one)
ENV MODE=STUB
#true or false flags
ENV REQUIRE_ACC=false
ENV EMPTY_DIR_NLST_ERROR=false
#passive mode data port or range (must be covered by EXPOSE)
ENV PASSIVE_PORTS=8821-8830

EXPOSE 21 8821-8830

RUN mkdir /opt/ftpStub
COPY MockFtpServer-3.3.1-talend-bsd44.jar /opt/ftpStub/
CMD java -DMODE=$MODE -jar /opt/ftpStub/MockFtpServer-3.3.1-talend-bsd44.jar
