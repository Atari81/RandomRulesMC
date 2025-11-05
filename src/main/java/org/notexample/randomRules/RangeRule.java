package org.notexample.randomRules;
import org.bukkit.GameRule;

public class RangeRule {
    GameRule rule;
    String description;
    int max;
    int min;

    public RangeRule(GameRule r, String t, int x, int n) {
        rule = r;
        description = t;
        max = x;
        min = n;
    }

    public void setRule(GameRule r) {
        rule = r;
    }

    public GameRule getRule() {
        return rule;
    }

    public void setDescription(String t) {
        description = t;
    }

    public String description() {
        return description;
    }

    public void setMax(int x) {
        max = x;
    }

    public int getMax() {
        return max;
    }

    public void setMin(int n) {
        min = n;
    }

    public int getMin() {
        return min;
    }
}
