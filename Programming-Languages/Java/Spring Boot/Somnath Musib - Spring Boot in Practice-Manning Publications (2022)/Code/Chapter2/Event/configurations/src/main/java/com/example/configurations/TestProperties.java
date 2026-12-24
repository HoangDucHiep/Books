package com.example.configurations;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;

@ConfigurationProperties("test.props")
public class TestProperties {
    private String key1;
    private String key2;
    private int key3;
    private int key4;

    @ConstructorBinding
    public TestProperties(String key1, String key2, int key3, int key4) {
        this.key1 = key1;
        this.key2 = key2;
        this.key3 = key3;
        this.key4 = key4;
    }

    public String getKey1() {
        return key1;
    }

    public void setKey1(String key1) {
        this.key1 = key1;
    }

    public String getKey2() {
        return key2;
    }

    public void setKey2(String key2) {
        this.key2 = key2;
    }

    public int getKey3() {
        return key3;
    }

    public void setKey3(int key3) {
        this.key3 = key3;
    }

    public int getKey4() {
        return key4;
    }

    public void setKey4(int key4) {
        this.key4 = key4;
    }

    @Override
    public String toString() {
        return "TestProperties{" +
                "key1='" + key1 + '\'' +
                ", key2='" + key2 + '\'' +
                ", key3=" + key3 +
                ", key4=" + key4 +
                '}';
    }


}
