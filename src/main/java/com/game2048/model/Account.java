package com.game2048.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Account implements Comparable<Account> {
    private long score;
    private String userName;
    private static List<Account> accounts = new ArrayList<>();

    public Account(String userName){
        this.userName = Objects.requireNonNullElse(userName, "Guest");
        this.score = 0;
    }

    public Account(String userName, long score) {
        this.userName = Objects.requireNonNullElse(userName, "Guest");
        this.score = score;
    }

    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public long getScore() {
        return score;
    }

    public void setScore(long score) {
        this.score = score;
    }

    public void addToScore(long points) {
        this.score += points;
    }

    public void updateHighScore(long newScore) {
        if (newScore > this.score) {
            this.score = newScore;
        }
    }

    @Override
    public int compareTo(Account other) {
        return Long.compare(other.score, this.score);
    }

    public static Account findAccount(String userName) {
        if (userName == null) return null;
        for (Account account : accounts) {
            if (account.getUserName().equalsIgnoreCase(userName)) {
                return account;
            }
        }return null;
    }

    public static Account createAccount(String userName) {
        Account existing = findAccount(userName);
        if (existing != null) {
            return existing;
        }
        Account newAccount = new Account(userName);
        accounts.add(newAccount);
        return newAccount;
    }

    public static List<Account> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public static void clearAccounts() {
        accounts.clear();
    }

}
