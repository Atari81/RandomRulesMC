package org.notexample.randomRules;
import org.bukkit.GameRule;

public class BooleanRule {
    GameRule rule;
    String ifTrue;
    String ifFalse;
    double probability;

    public BooleanRule(GameRule r, String t, String f) {
        rule = r;
        ifTrue = t;
        ifFalse = f;
        probability = 0.5; // 0 for always false, 1 for always true
    }

    public BooleanRule(GameRule r, String t, String f, double p) {
        this(r, t, f);
        probability = p;
    }

    public void setRule(GameRule r) {
        rule = r;
    }

    public GameRule getRule() {
        return rule;
    }

    public void setIfTrue(String t) {
        ifTrue = t;
    }

    public void setIfFalse(String f) {
        ifFalse = f;
    }

    public String ifTrue() {
        return ifTrue;
    }

    public String ifFalse() {
        return ifFalse;
    }

    public void setProbability(double p) {
        probability = p;
    }

    public double getProbability() {
        return probability;
    }
}
