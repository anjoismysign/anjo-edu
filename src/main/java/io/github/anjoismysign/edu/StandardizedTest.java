package io.github.anjoismysign.edu;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class StandardizedTest {
    private @NotNull String question;
    private @NotNull String a;
    private @NotNull String b;
    private @NotNull String c;
    private @NotNull String d;

    public StandardizedTest(
            @NotNull String question,
            @NotNull String a,
            @NotNull String b,
            @NotNull String c,
            @NotNull String d
    ) {
        this.question = question;
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    public @NotNull String getQuestion() {
        return question;
    }

    public void setQuestion(@NotNull String question) {
        this.question = question;
    }

    public @NotNull String getA() {
        return a;
    }

    public void setA(@NotNull String a) {
        this.a = a;
    }

    public @NotNull String getB() {
        return b;
    }

    public void setB(@NotNull String b) {
        this.b = b;
    }

    public @NotNull String getC() {
        return c;
    }

    public void setC(@NotNull String c) {
        this.c = c;
    }

    public @NotNull String getD() {
        return d;
    }

    public void setD(@NotNull String d) {
        this.d = d;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (StandardizedTest) obj;
        return Objects.equals(this.question, that.question) &&
                Objects.equals(this.a, that.a) &&
                Objects.equals(this.b, that.b) &&
                Objects.equals(this.c, that.c) &&
                Objects.equals(this.d, that.d);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, a, b, c, d);
    }

    @Override
    public String toString() {
        return "StandardizedTest[" +
                "question=" + question + ", " +
                "a=" + a + ", " +
                "b=" + b + ", " +
                "c=" + c + ", " +
                "d=" + d + ']';
    }

}
