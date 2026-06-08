@echo off
echo ================================================
echo    Lancement WordCount avec CombineFileInputFormat
echo ================================================

set HADOOP_HOME=C:\hadoop-3.3.6
set JAVA_HOME=C:\Progra~1\Java\jdk1.8.0_202

set CLASSPATH=target\SmallFileCombine.jar
set CLASSPATH=%CLASSPATH%;%HADOOP_HOME%\share\hadoop\common\*
set CLASSPATH=%CLASSPATH%;%HADOOP_HOME%\share\hadoop\common\lib\*
set CLASSPATH=%CLASSPATH%;%HADOOP_HOME%\share\hadoop\mapreduce\*
set CLASSPATH=%CLASSPATH%;%HADOOP_HOME%\share\hadoop\hdfs\*
set CLASSPATH=%CLASSPATH%;%HADOOP_HOME%\share\hadoop\yarn\*

echo Lancement du job en mode local...

java -cp "%CLASSPATH%" com.hatime.WordCountWithCombine input output

echo.
echo Fin du job.
pause