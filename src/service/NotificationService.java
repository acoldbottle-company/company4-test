package src.service;

import java.util.List;
import java.util.Map;

public class NotificationService {

    public enum Status {
        SUCCESS,
        FAIL,
        PENDING
    }

    public static class Notification {
        private String userId;
        private String channel;   // EMAIL, SMS, PUSH
        private Status status;
        private int retryCount;
        private long createdAt;

        public Notification(String userId, String channel, Status status, int retryCount, long createdAt) {
            this.userId = userId;
            this.channel = channel;
            this.status = status;
            this.retryCount = retryCount;
            this.createdAt = createdAt;
        }

        public String getUserId() {
            return userId;
        }

        public String getChannel() {
            return channel;
        }

        public Status getStatus() {
            return status;
        }

        public int getRetryCount() {
            return retryCount;
        }

        public long getCreatedAt() {
            return createdAt;
        }
    }

    /**
     * TODO 1
     *
     * userId 별 알림 개수를 집계하세요.
     *
     * return:
     * {
     *   "u1": 3,
     *   "u2": 1
     * }
     */
    public Map<String, Integer> countNotificationsByUser(List<Notification> notifications) {
        return null;
    }

    /**
     * TODO 2
     *
     * 실패(FAIL) 상태인 알림만 반환하세요.
     */
    public List<Notification> findFailedNotifications(List<Notification> notifications) {
        return null;
    }

    /**
     * TODO 3
     *
     * retryCount가 가장 높은 알림을 반환하세요.
     *
     * retryCount가 같으면 createdAt이 더 작은(더 오래된) 알림을 반환하세요.
     */
    public Notification findHighestRetryNotification(List<Notification> notifications) {
        return null;
    }

    /**
     * TODO 4
     *
     * channel 별 알림 개수를 집계하세요.
     *
     * return:
     * {
     *   "EMAIL": 2,
     *   "SMS": 1,
     *   "PUSH": 3
     * }
     */
    public Map<String, Integer> countNotificationsByChannel(List<Notification> notifications) {
        return null;
    }

    /**
     * TODO 5
     *
     * createdAt 기준 오름차순 정렬하세요.
     * createdAt이 같으면 userId 오름차순
     */
    public List<Notification> sortByCreatedAt(List<Notification> notifications) {
        return null;
    }

    /**
     * TODO 6
     *
     * userId별 FAIL 상태 알림 개수를 집계하세요.
     *
     * return:
     * {
     *   "u1": 2,
     *   "u2": 1
     * }
     */
    public Map<String, Integer> countFailedNotificationsByUser(List<Notification> notifications) {
        return null;
    }

    /**
     * TODO 7
     *
     * SUCCESS 상태인 알림만 대상으로,
     * userId별 가장 최근(createdAt이 가장 큰) 알림을 반환하세요.
     *
     * return:
     * {
     *   "u1": Notification(...),
     *   "u2": Notification(...)
     * }
     */
    public Map<String, Notification> findLatestSuccessNotificationByUser(List<Notification> notifications) {
        return null;
    }

    /**
     * TODO 8
     *
     * FAIL 상태이면서 retryCount가 3 이상인 알림만 반환하세요.
     * createdAt 기준 오름차순으로 반환하세요.
     */
    public List<Notification> findRetryTargets(List<Notification> notifications) {
        return null;
    }
}
