    package util;

    import entity.ParkingTicket;

    public final class ParkingTicketIdGenerator {
        private ParkingTicketIdGenerator(){}
        private static int lastId=0;
        public static int generateId(){
            lastId=lastId+1;
            return lastId;
        }
    }
