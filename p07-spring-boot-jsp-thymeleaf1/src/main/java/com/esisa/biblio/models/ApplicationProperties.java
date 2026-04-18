package com.esisa.biblio.models;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("classpath:config.properties")
public class ApplicationProperties {
	@Value("${spring.application.name}")
	private String name;
	@Value("${server.servlet.context-path}")
	private String path;
	@Value("${server.port}")
	private String port;
	
	@Value("${esisa.ds.source}")
	private String dsName;
	@Value("${esisa.ds.driver}")
	private String dsDriver;
	@Value("${esisa.ds.user}")
	private String dsUser;
	@Value("${esisa.ds.password}")
	private String dsPassword;
	
	@Value("${user.name}")
	private String userName;
	@Value("${java.specification.name}")
	private String javaName;
	@Value("${java.home}")
	private String javaHome;
	@Value("${java.runtime.name}")
	private String jre;
	@Value("${java.version}")
	private String javaVersion;
	@Value("${java.vendor}")
	private String javaVendor;
	@Value("${java.version.date}")
	private String javaVersionDate;
	@Value("${java.vendor.url}")
	private String javaVendorUrl;
	
	public ApplicationProperties() {
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getDsName() {
		return dsName;
	}

	public void setDsName(String dsName) {
		this.dsName = dsName;
	}

	public String getDsDriver() {
		return dsDriver;
	}

	public void setDsDriver(String dsDriver) {
		this.dsDriver = dsDriver;
	}

	public String getDsUser() {
		return dsUser;
	}

	public void setDsUser(String dsUser) {
		this.dsUser = dsUser;
	}

	public String getDsPassword() {
		return dsPassword;
	}

	public void setDsPassword(String dsPassword) {
		this.dsPassword = dsPassword;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getJavaName() {
		return javaName;
	}

	public void setJavaName(String javaName) {
		this.javaName = javaName;
	}

	public String getJavaHome() {
		return javaHome;
	}

	public void setJavaHome(String javaHome) {
		this.javaHome = javaHome;
	}

	public String getJre() {
		return jre;
	}

	public void setJre(String jre) {
		this.jre = jre;
	}

	public String getJavaVersion() {
		return javaVersion;
	}

	public void setJavaVersion(String javaVersion) {
		this.javaVersion = javaVersion;
	}

	public String getJavaVendor() {
		return javaVendor;
	}

	public void setJavaVendor(String javaVendor) {
		this.javaVendor = javaVendor;
	}

	public String getJavaVersionDate() {
		return javaVersionDate;
	}

	public void setJavaVersionDate(String javaVersionDate) {
		this.javaVersionDate = javaVersionDate;
	}

	public String getJavaVendorUrl() {
		return javaVendorUrl;
	}

	public void setJavaVendorUrl(String javaVendorUrl) {
		this.javaVendorUrl = javaVendorUrl;
	}
	
	
}
