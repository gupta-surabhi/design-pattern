package com.example.interview.designpatterns.buildercreational.fluentbuilderForHouse;

public class House {

    private final String foundation;
    private final String walls;
    private final String roof;

    private final boolean garage;
    private final boolean garden;
    private final boolean pool;

    private House(Builder builder) {

        this.foundation = builder.foundation;
        this.walls = builder.walls;
        this.roof = builder.roof;

        this.garage = builder.garage;
        this.garden = builder.garden;
        this.pool = builder.pool;
    }

    @Override
    public String toString() {

        return "House{" +
                "foundation='" + foundation + '\'' +
                ", walls='" + walls + '\'' +
                ", roof='" + roof + '\'' +
                ", garage=" + garage +
                ", garden=" + garden +
                ", pool=" + pool +
                '}';
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private String foundation;
        private String walls;
        private String roof;

        private boolean garage;
        private boolean garden;
        private boolean pool;

        private boolean foundationBuilt;
        private boolean wallsBuilt;

        public Builder foundation(String value) {
            this.foundation = value;
            this.foundationBuilt = true;
            return this;
        }

        public Builder walls(String value) {
            if (!foundationBuilt) {
                throw new IllegalStateException(
                        "Foundation must be built first");
            }
            this.walls = value;
            this.wallsBuilt = true;
            return this;
        }

        public Builder roof(String value) {
            if (!wallsBuilt) {
                throw new IllegalStateException("Walls must be built first");
            }
            this.roof = value;
            return this;
        }

        public Builder garage(boolean value) {
            this.garage = value;
            return this;
        }

        public Builder garden(boolean value) {
            this.garden = value;
            return this;
        }

        public Builder pool(boolean value) {
            this.pool = value;
            return this;
        }

        public House build() {
            if (foundation == null) {
                throw new IllegalStateException("Foundation required");
            }

            if (walls == null) {
                throw new IllegalStateException("Walls required");
            }

            if (roof == null) {
                throw new IllegalStateException("Roof required");
            }
            return new House(this);
        }
    }
}