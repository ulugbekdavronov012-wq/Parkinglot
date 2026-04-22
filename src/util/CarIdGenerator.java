package util;



    public final class CarIdGenerator {
        private CarIdGenerator() {}

        private static int lastId = 0;

        public static int generateId() {
            lastId = lastId + 1;
            return lastId;
        }
    }


