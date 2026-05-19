package com.jcwhmn.demo.entity.e2e;

import com.jcwhmn.annotations.MapperAuto;
import java.util.List;
import java.util.Set;

@MapperAuto(sourceEntity = Customer.class)
public class CustomerDTO {
    private Long id;
    private String username;
    private String email;
    private Integer age;
    private Boolean active;
    private List<String> phoneNumbers;
    private Set<String> roles;
    private String[] preferences;
    private String registeredDateStr;
    private String lastLoginStr;
    private String accountBalanceStr;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public List<String> getPhoneNumbers() { return phoneNumbers; }
    public void setPhoneNumbers(List<String> phoneNumbers) { this.phoneNumbers = phoneNumbers; }
    public Set<String> getRoles() { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }
    public String[] getPreferences() { return preferences; }
    public void setPreferences(String[] preferences) { this.preferences = preferences; }
    public String getRegisteredDateStr() { return registeredDateStr; }
    public void setRegisteredDateStr(String registeredDateStr) { this.registeredDateStr = registeredDateStr; }
    public String getLastLoginStr() { return lastLoginStr; }
    public void setLastLoginStr(String lastLoginStr) { this.lastLoginStr = lastLoginStr; }
    public String getAccountBalanceStr() { return accountBalanceStr; }
    public void setAccountBalanceStr(String accountBalanceStr) { this.accountBalanceStr = accountBalanceStr; }
}