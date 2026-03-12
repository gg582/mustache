package com.mustache;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * systemctl 출력 결과에서 핵심 정보를 추출하여 한국어로 변환하는 클래스
 */
public class SystemdParser {
    // Active 라인 파싱을 위한 정규표현식
    // (Java 문자열 내에서는 역슬래시를 두 번 써야 합니다)
    private static final Pattern ACTIVE_PATTERN = Pattern.compile("Active:\\s+(\\w+)\\s+\\(([^)]+)\\).*since\\s+([^;]+);\\s+(.+)");

    public static void parseAndPrint(String line) {
        String trimmed = line.trim();

        // "Active:"로 시작하는 라인만 골라서 처리
        if (trimmed.startsWith("Active:")) {
            Matcher matcher = ACTIVE_PATTERN.matcher(trimmed);
            if (matcher.find()) {
                String status = matcher.group(1);      // 예: active
                String description = matcher.group(2); // 예: running
                String duration = matcher.group(4);    // 예: 2h 32min ago

                System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                System.out.printf("🟢 상태: %s (%s)\n",
                    status.equals("active") ? "정상 작동 중" : "중지됨", description);
                System.out.printf("⏱️ 경과: %s\n", duration.replace("ago", "전"));
                System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            }
        }
    }
}
