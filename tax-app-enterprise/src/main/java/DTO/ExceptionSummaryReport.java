package DTO;

import java.util.Map;

public class ExceptionSummaryReport {
    private long totalExceptions;
    private long highCount;
    private long mediumCount;
    private long lowCount;
    private Map<String, Long> customerWiseCounts;

    public ExceptionSummaryReport(long totalExceptions,
                                  long highCount,
                                  long mediumCount,
                                  long lowCount,
                                  Map<String, Long> customerWiseCounts) {
        this.totalExceptions = totalExceptions;
        this.highCount = highCount;
        this.mediumCount = mediumCount;
        this.lowCount = lowCount;
        this.customerWiseCounts = customerWiseCounts;
    }

	public long getTotalExceptions() {
		return totalExceptions;
	}

	public void setTotalExceptions(long totalExceptions) {
		this.totalExceptions = totalExceptions;
	}

	public long getHighCount() {
		return highCount;
	}

	public void setHighCount(long highCount) {
		this.highCount = highCount;
	}

	public long getMediumCount() {
		return mediumCount;
	}

	public void setMediumCount(long mediumCount) {
		this.mediumCount = mediumCount;
	}

	public long getLowCount() {
		return lowCount;
	}

	public void setLowCount(long lowCount) {
		this.lowCount = lowCount;
	}

	public Map<String, Long> getCustomerWiseCounts() {
		return customerWiseCounts;
	}

	public void setCustomerWiseCounts(Map<String, Long> customerWiseCounts) {
		this.customerWiseCounts = customerWiseCounts;
	}

   
}

