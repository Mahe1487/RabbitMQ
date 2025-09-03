package com.eazybytes.accounts.functions;

import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.eazybytes.accounts.service.IAccountsService;

@Configuration
public class AccountsFunctions {

	private static final Logger logger = LoggerFactory.getLogger(AccountsFunctions.class);
	
	@Bean
	Consumer<Long> updateCommunication(IAccountsService iAccountsService){
		return accountNumber -> {
			logger.info("updating communication status for the accounts number : {}",accountNumber);
			iAccountsService.updateCommunicationStatus(accountNumber);
		};
	}
}
