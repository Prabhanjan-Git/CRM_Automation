package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import model.OmOrderRecord;
import model.Agent;
import model.SmsNotificationAudit;
import model.UserActivityHistory;
import model.UserAuditLog;
import utils.LoggerUtils;

public class PostPaidCrmDAO {

	/*
	 * get otp from cmn_usr_otp_transaction_history by user name
	 */
	public static String getOtpForUser(String username) {
		try {
			Connection conn = DBManager.getConnection();

			String sql = "SELECT o.otp " + "FROM users.cmn_user_mstr u "
					+ "JOIN users.cmn_usr_otp_transaction_history o ON u.id = o.user_id " + "WHERE u.username = ? "
					+ "ORDER BY o.id DESC " + "LIMIT 1";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, username);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				LoggerUtils.info("OTP Feteched from DB");
				return rs.getString("otp");
			}

		} catch (Exception e) {
			LoggerUtils.error("Failed to Get OTP from DB");
			e.getMessage();
		}

		return null;
	}

	/**
	 * Gets the latest temporary password activity for the specified user.
	 */
	public static String getTempPassword(String username) {

		String sql = "SELECT activity " + "FROM users.cmn_user_activity_history " + "WHERE username = ? "
				+ "ORDER BY created_on DESC " + "LIMIT 1";

		try (Connection conn = DBManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, username);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					LoggerUtils.info("Temporary password activity fetched from DB");

					String tempPasswordString = rs.getString("activity");

					if (tempPasswordString == null || tempPasswordString.isEmpty()) {
						return "";
					}

					String[] parts = tempPasswordString.split("\\|");

					if (parts.length < 2) {
						LoggerUtils.error("Temporary password activity does not contain the expected separator");
						return "";
					}

					return parts[1].trim();
				}
			}

		} catch (Exception e) {
			LoggerUtils.error("Failed to get temporary password from DB: " + e.getMessage());
		}

		return null;
	}

	public static UserActivityHistory getUserActivityHistory() {
		try {
			Connection conn = DBManager.getConnection();

			String query = "SELECT * FROM users.cmn_user_activity_history ORDER BY created_on DESC LIMIT 1";

			PreparedStatement ps = conn.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				UserActivityHistory userActivityHistory = new UserActivityHistory();

				userActivityHistory.setId(rs.getLong("id"));
				userActivityHistory.setUsername(rs.getString("username"));
				userActivityHistory.setActivity(rs.getString("activity"));
				userActivityHistory.setCreatedOn(rs.getTimestamp("created_on").toLocalDateTime());
				userActivityHistory.setCreatedBy(rs.getString("created_by"));
				userActivityHistory.setEntityVersion(rs.getInt("entity_version"));
				userActivityHistory.setCorrelationId(rs.getString("correlation_id"));

				return userActivityHistory;
			}
		} catch (Exception e) {
			throw new RuntimeException("DB Query failed", e);

		}

		return null;

	}

	/*
	 * Get latest audit log details by username
	 */
	public static UserAuditLog getLatestAuditLogForUser(String username) {
		try {
			Connection conn = DBManager.getConnection();

			String sql = "SELECT a.ui_control, a.session_id, a.pod_ip, a.node_ip "
					+ "FROM audit.crm_ui_activity_audit a " + "JOIN users.cmn_user_mstr u ON u.id = a.user_id "
					+ "WHERE u.username = ? " + "ORDER BY a.crtd_on DESC " + "LIMIT 1";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, username);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				UserAuditLog auditLog = new UserAuditLog();

				auditLog.setUiControl(rs.getString("ui_control"));
				auditLog.setSessionId(rs.getString("session_id"));
				auditLog.setPodIp(rs.getString("pod_ip"));
				auditLog.setNodeIp(rs.getString("node_ip"));

				LoggerUtils.info("Latest audit log fetched from DB");

				return auditLog;
			}

		} catch (Exception e) {
			LoggerUtils.error("Failed to get latest audit log from DB");
		}

		return null;
	}

	public static Agent getAgentDetails() {

		try {
			Connection conn = DBManager.getConnection();

			String query = "SELECT * FROM users.cmn_user_mstr WHERE username='CHANGE_ME'";

			PreparedStatement ps = conn.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				Agent user = new Agent();

				user.setId(rs.getInt("id"));
				user.setUserId(rs.getString("user_id"));
				user.setCreatedAt(null);
				user.setFirstName(rs.getString("firstname"));
				user.setLastName(rs.getString("lastname"));
				user.setUsername(rs.getString("username"));
				user.setMsisdn(rs.getString("msisdn"));
				user.setPrimaryGroup(rs.getString("primary_group"));
				user.setPrimarySubGroup(rs.getString("primary_sub_group"));
				user.setEmail(rs.getString("email"));
				user.setLastLoginAt(rs.getTimestamp("last_login_at"));
				user.setCreatedBy(rs.getString("crtd_by"));
				user.setCreatedOn(rs.getTimestamp("crtd_on"));
				user.setUpdatedBy(rs.getString("updtd_by"));
				user.setUpdatedOn(rs.getTimestamp("updtd_on"));
				user.setEntityVersion(rs.getInt("entity_version"));
				user.setCircleId(rs.getString("circle_id"));

				return user;

			}

		} catch (Exception e) {
			throw new RuntimeException("DB Query failed", e);
		}

		return null;
	}

	public static SmsNotificationAudit getLatestSmsNotificationAudit(String srNumber, String templateId) {

		String sql = "SELECT " + "id, " + "notification_id, " + "message_id, " + "request_id, " + "sender_msisdn, "
				+ "notification_txt, " + "template_id, " + "template_mstr_id, " + "stts, " + "error_cde, "
				+ "\"error\", " + "provider_nme, " + "provider_ref_id, " + "sr_num, " + "customer_id, " + "crtd_on, "
				+ "updtd_on, " + "correlation_id, " + "trace_id, " + "cstmr_msisdn "
				+ "FROM notification.cmn_ntfctn_sms_audit " + "WHERE sr_num = ? " + "AND template_id = ? "
				+ "ORDER BY crtd_on DESC, id DESC " + "LIMIT 1";

		try {
			Connection connection = NotificationDBManager.getConnection();

			try (PreparedStatement statement = connection.prepareStatement(sql)) {

				statement.setString(1, srNumber);

				statement.setString(2, templateId);

				try (ResultSet resultSet = statement.executeQuery()) {

					if (!resultSet.next()) {

						LoggerUtils.info("No matching SMS notification audit found" + " | SR available: "
								+ (srNumber != null) + " | Template: " + templateId);

						return null;
					}

					SmsNotificationAudit audit = new SmsNotificationAudit();

					audit.setId(resultSet.getLong("id"));

					audit.setNotificationId(resultSet.getString("notification_id"));

					audit.setMessageId(resultSet.getString("message_id"));

					audit.setRequestId(resultSet.getString("request_id"));

					audit.setSenderMsisdn(resultSet.getString("sender_msisdn"));

					audit.setCustomerMsisdn(resultSet.getString("cstmr_msisdn"));

					audit.setNotificationText(resultSet.getString("notification_txt"));

					audit.setTemplateId(resultSet.getString("template_id"));

					audit.setTemplateMasterId(resultSet.getString("template_mstr_id"));

					audit.setStatus(resultSet.getString("stts"));

					audit.setErrorCode(resultSet.getString("error_cde"));

					audit.setError(resultSet.getString("error"));

					audit.setProviderName(resultSet.getString("provider_nme"));

					audit.setProviderReferenceId(resultSet.getString("provider_ref_id"));

					audit.setSrNumber(resultSet.getString("sr_num"));

					Timestamp createdTimestamp = resultSet.getTimestamp("crtd_on");

					if (createdTimestamp != null) {

						audit.setCreatedOn(createdTimestamp.toLocalDateTime());
					}

					Timestamp updatedTimestamp = resultSet.getTimestamp("updtd_on");

					if (updatedTimestamp != null) {

						audit.setUpdatedOn(updatedTimestamp.toLocalDateTime());
					}

					LoggerUtils.info("SMS notification audit fetched" + " | Audit ID: " + audit.getId()
							+ " | Template: " + audit.getTemplateId() + " | Status: " + audit.getStatus());

					return audit;
				}
			}

		} catch (Exception e) {

			throw new RuntimeException("Failed to query SMS notification audit" + " | Template: " + templateId
					+ " | Reason: " + e.getMessage(), e);
		}
	}
	public static OmOrderRecord getOmOrderByOrderId(
	        String orderId) {

	    if (orderId == null
	            || orderId.isBlank()) {

	        throw new IllegalArgumentException(
	                "Order ID cannot be null or blank"
	        );
	    }

	    String sql =
	            "SELECT "
	                    + "id, "
	                    + "order_id, "
	                    + "external_ref_id, "
	                    + "created_date, "
	                    + "submit_date, "
	                    + "status, "
	                    + "status_reason, "
	                    + "order_total, "
	                    + "order_reason, "
	                    + "channel_id, "
	                    + "interaction_id, "
	                    + "correlation_id, "
	                    + "crtd_on, "
	                    + "crtd_by, "
	                    + "updtd_on, "
	                    + "updtd_by, "
	                    + "retry_count, "
	                    + "msisdn, "
	                    + "order_category, "
	                    + "completion_date, "
	                    + "circle_name "
	                    + "FROM ordermanagement.om_ord "
	                    + "WHERE order_id = ? "
	                    + "ORDER BY crtd_on DESC, id DESC "
	                    + "LIMIT 1";

	    try {
            Connection connection =
                    OmDBManager.getConnection();

	        /*
	         * Do not close the ThreadLocal connection here.
	         * Hooks/DBManager will close it after the scenario.
	         */
	        try (
	                PreparedStatement statement =
	                        connection.prepareStatement(
	                                sql
	                        )
	        ) {
	            statement.setString(
	                    1,
	                    orderId.trim()
	            );

	            LoggerUtils.info(
	                    "Querying OM order"
	                            + " | Order ID available: true"
	            );

	            try (
	                    ResultSet resultSet =
	                            statement.executeQuery()
	            ) {
	                if (!resultSet.next()) {

	                    LoggerUtils.info(
	                            "OM order was not found"
	                                    + " | Order ID available: true"
	                    );

	                    return null;
	                }

	                OmOrderRecord order =
	                        new OmOrderRecord();

	                order.setId(
	                        resultSet.getLong("id")
	                );

	                order.setOrderId(
	                        resultSet.getString("order_id")
	                );

	                order.setExternalReferenceId(
	                        resultSet.getString(
	                                "external_ref_id"
	                        )
	                );

	                order.setCreatedDate(
	                        toLocalDateTime(
	                                resultSet.getTimestamp(
	                                        "created_date"
	                                )
	                        )
	                );

	                order.setSubmittedDate(
	                        toLocalDateTime(
	                                resultSet.getTimestamp(
	                                        "submit_date"
	                                )
	                        )
	                );

	                order.setStatus(
	                        resultSet.getString("status")
	                );

	                order.setStatusReason(
	                        resultSet.getString(
	                                "status_reason"
	                        )
	                );

	                order.setOrderTotal(
	                        resultSet.getBigDecimal(
	                                "order_total"
	                        )
	                );

	                order.setOrderReason(
	                        resultSet.getString(
	                                "order_reason"
	                        )
	                );

	                order.setChannelId(
	                        resultSet.getString(
	                                "channel_id"
	                        )
	                );

	                order.setInteractionId(
	                        resultSet.getString(
	                                "interaction_id"
	                        )
	                );

	                order.setCorrelationId(
	                        resultSet.getString(
	                                "correlation_id"
	                        )
	                );

	                order.setCreatedOn(
	                        toLocalDateTime(
	                                resultSet.getTimestamp(
	                                        "crtd_on"
	                                )
	                        )
	                );

	                order.setCreatedBy(
	                        resultSet.getString(
	                                "crtd_by"
	                        )
	                );

	                order.setUpdatedOn(
	                        toLocalDateTime(
	                                resultSet.getTimestamp(
	                                        "updtd_on"
	                                )
	                        )
	                );

	                order.setUpdatedBy(
	                        resultSet.getString(
	                                "updtd_by"
	                        )
	                );

	                Object retryCount =
	                        resultSet.getObject(
	                                "retry_count"
	                        );

	                if (retryCount instanceof Number) {

	                    order.setRetryCount(
	                            ((Number) retryCount)
	                                    .intValue()
	                    );
	                }

	                order.setMsisdn(
	                        resultSet.getString("msisdn")
	                );

	                order.setOrderCategory(
	                        resultSet.getString(
	                                "order_category"
	                        )
	                );

	                order.setCompletionDate(
	                        toLocalDateTime(
	                                resultSet.getTimestamp(
	                                        "completion_date"
	                                )
	                        )
	                );

	                order.setCircleName(
	                        resultSet.getString(
	                                "circle_name"
	                        )
	                );

	                LoggerUtils.info(
	                        "OM order fetched from database"
	                                + " | DB record ID: "
	                                + order.getId()
	                                + " | Status: "
	                                + order.getStatus()
	                                + " | Created On available: "
	                                + (order.getCreatedOn() != null)
	                                + " | Created By available: "
	                                + isNonBlank(
	                                        order.getCreatedBy()
	                                )
	                );

	                return order;
	            }
	        }

	    } catch (Exception exception) {

	        throw new RuntimeException(
	                "Failed to query OM order"
	                        + " | Order ID available: true"
	                        + " | Reason: "
	                        + exception.getMessage(),
	                exception
	        );
	    }
	}
	private static LocalDateTime toLocalDateTime(
	        Timestamp timestamp) {

	    return timestamp == null
	            ? null
	            : timestamp.toLocalDateTime();
	}
	private static boolean isNonBlank(
	        String value) {

	    return value != null
	            && !value.isBlank();
	}

}
