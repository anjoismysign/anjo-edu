package io.github.anjoismysign.edu;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class StandardizedTest {
    private @NotNull String question;
    private @NotNull String a;
    private @NotNull String b;
    private @NotNull String c;
    private @NotNull String d;
    private char answer;

    public StandardizedTest(
            @NotNull String question,
            @NotNull String a,
            @NotNull String b,
            @NotNull String c,
            @NotNull String d,
            char answer
    ) {
        this.question = question;
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.answer = answer;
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

    public char getAnswer() {
        return answer;
    }

    public void setAnswer(char answer) {
        this.answer = answer;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StandardizedTest that = (StandardizedTest) o;
        return answer == that.answer && Objects.equals(question, that.question) && Objects.equals(a, that.a) && Objects.equals(b, that.b) && Objects.equals(c, that.c) && Objects.equals(d, that.d);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, a, b, c, d, answer);
    }

    @Override
    public String toString() {
        return "StandardizedTest{" +
                "question='" + question + '\'' +
                ", a='" + a + '\'' +
                ", b='" + b + '\'' +
                ", c='" + c + '\'' +
                ", d='" + d + '\'' +
                ", answer=" + answer +
                '}';
    }
}
