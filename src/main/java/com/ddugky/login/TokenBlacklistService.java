package com.ddugky.login;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class TokenBlacklistService {
	
	/*private final Set<String> blacklist = ConcurrentHashMap.newKeySet();

    public void blacklistToken(String token) {
        blacklist.add(token);
    }

    public boolean isBlacklisted(String token) {
        return blacklist.contains(token);
    }*/
	
	private final Map<String, Date> blacklist = new ConcurrentHashMap<>();

    public void blacklistToken(String token, Date expiryDate) {
        blacklist.put(token, expiryDate);
    }

    public boolean isBlacklisted(String token) {
        if (!blacklist.containsKey(token)) {
            return false;
        }

        // Auto remove expired tokens
        Date expiry = blacklist.get(token);
        if (expiry.before(new Date())) {
            blacklist.remove(token);
            return false;
        }

        return true;
    }

}
