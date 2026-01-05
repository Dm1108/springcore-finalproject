package sorokin.school.springcore.model;

import java.math.BigDecimal;

public class Account {

    private Long id;
    private Long userId;
    private BigDecimal moneyAmount;

    public Account(Long id, Long userId, BigDecimal moneyAmount) {
        this.id = id;
        this.userId = userId;
        this.moneyAmount = moneyAmount;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getMoneyAmount() {
        return moneyAmount;
    }

    public BigDecimal subtractFromMoneyAmount(BigDecimal amount) {
        this.moneyAmount = moneyAmount.subtract(amount);
        return this.moneyAmount;
    }

    public BigDecimal addMoneyAmount(BigDecimal amount) {
        this.moneyAmount = moneyAmount.add(amount);
        return this.moneyAmount;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", userId=" + userId +
                ", moneyAmount=" + moneyAmount +
                '}';
    }
}
