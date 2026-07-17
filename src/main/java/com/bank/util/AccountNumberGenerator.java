package com.bank.util;

import java.util.Random;

public class AccountNumberGenerator {

	public static String generateAccountNumber() {

		Random random = new Random();

		int number = 100000 + random.nextInt(900000);

		return "ACC" + number;
	}

}