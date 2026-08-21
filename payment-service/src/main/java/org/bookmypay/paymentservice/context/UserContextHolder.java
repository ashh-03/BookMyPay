//package org.bookmypay.paymentservice.context;
//
////-------this holds user information-----
//
//public class UserContextHolder {
//
//
//
//    //------------Stores data per thread--------------
//// it does not create thread like :-
//// Tomcat
//// thread pool
////ExecutorService
////Spring WebFlux event loops
////Application server
//    private static final ThreadLocal<UserContext> context =
//            new ThreadLocal<>();
//
//
//    //-------this can be use but @reqallargscontructor and we cannot call with class name....
//    //-------we need to @autowired everywhere we need to use...
////    private final ThreadLocal<UserContext> context =
////            new ThreadLocal<>();
//
//    public static void set(UserContext userContext){
//
//        context.set(userContext);
//
//    }
//
//
//
//    public static UserContext get(){
//
//        return context.get();
//
//    }
//
//
//
//    public static void clear(){
//
//        context.remove();
//
//    }
//
//}