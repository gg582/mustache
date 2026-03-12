package com.mustache;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;

/**
 * [진짜 연동 버전]
 * systemctl 명령을 실제로 실행하여 결과를 파싱합니다.
 */
@Command(name = "mustache", mixinStandardHelpOptions = true, version = "1.0",
        description = "실제 systemd 유닛 상태를 한국어로 해석하여 출력합니다.")
public class MustacheApp implements Callable<Integer> {

    @Parameters(index = "0", description = "조회할 systemd 유닛 이름 (예: dbus.socket)")
    private String unitName;

    @Override
    public Integer call() {
        // 실제 시스템 명령 실행 도구 생성
        ProcessBuilder pb = new ProcessBuilder("systemctl", "status", unitName);

        try {
            // 프로세스 시작
            Process process = pb.start();

            // 표준 출력(stdout)을 한 줄씩 읽어오기
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {

                String line;
                System.out.println("🔍 [" + unitName + "] 유닛 분석 결과:");

                while ((line = reader.readLine()) != null) {
                    // 이제 가짜 데이터가 아닌, 실제 출력 라인을 파서로 보냅니다.
                    SystemdParser.parseAndPrint(line);
                }
            }

            return process.waitFor(); // 실행 결과 상태 코드 반환
        } catch (Exception e) {
            System.err.println("❌ 시스템 명령 실행 중 오류 발생: " + e.getMessage());
            return 1;
        }
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new MustacheApp()).execute(args);
        System.exit(exitCode);
    }
}
