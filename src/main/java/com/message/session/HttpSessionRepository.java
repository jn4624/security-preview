package com.message.session;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@Component
public class HttpSessionRepository implements HttpSessionListener {

	private static final Logger log = LoggerFactory.getLogger(HttpSessionRepository.class);
	private final Map<String, HttpSession> sessions = new ConcurrentHashMap<>();

	public HttpSession findById(String sessionId) {
		return sessions.get(sessionId);
	}

	// 세션이 생성되었을 때
	@Override
	public void sessionCreated(HttpSessionEvent se) {
		sessions.put(se.getSession().getId(), se.getSession());
		log.info("Session created: {}", se.getSession().getId());
	}

	// 세션이 삭제되었을 때
	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		sessions.remove(se.getSession().getId());
		log.info("Session destroyed: {}", se.getSession().getId());
	}
}
