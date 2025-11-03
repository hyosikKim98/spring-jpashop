package jpabook.jpashop.service;

import jpabook.jpashop.domain.*;
import jpabook.jpashop.domain.item.Item;
import jpabook.jpashop.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class OrderService {
//    private final OrderRepository orderRepository;
    private final MemberRepository memberRepository;
    private final ItemRepository itemRepository;

    private final OrderSubRepository subRepository;

    /**
     *  주문
     */
    @Transactional
    public Long order(Long memberId, Long itemId, int count) {

        //엔티티 조회
        Member member = memberRepository.findOne(memberId);
        Item item = itemRepository.findOne(itemId);

        //배송정보 생성
        Delivery delivery = new Delivery();
        delivery.setAddress(member.getAddress());
        delivery.setStatus(DeliveryStatus.READY);

        //주문상품 생성
        OrderItem orderItem = OrderItem.createOrderItem(item, item.getPrice(), count);

        //주문 생성
        Order order = Order.createOrder(member, delivery, orderItem); // cascade

        //주문 저장
//        orderRepository.save(order);
        subRepository.save(order);
        return order.getId();
    }

    /**
     * 주문 취소
     */
    @Transactional
    public void cancelOrder(Long orderId) {

        // 주문 엔테테 조회
//        Order order = orderRepository.findOne(orderId);
        Order order = subRepository.findById(orderId).orElse(null);
        // 주문 취소
        order.cancel();
    }

    /**
     * 주문 검색
     */
    public List<Order> findOrders(OrderSearch orderSearch){
//        return orderRepository.findAllByString(orderSearch);
        // null 방어 로직
        if (orderSearch == null) {
            return subRepository.findAll();
        }

        String name = orderSearch.getMemberName();
        OrderStatus status = orderSearch.getOrderStatus();

        // 둘 다 비어 있으면 전체 조회
        if ((name == null || name.isBlank()) && status == null) {
            return subRepository.findAll();
        }

        // 이름만 있는 경우
        if (status == null && name != null && !name.isBlank()) {
            return subRepository.findAllByMember_Name(name);
        }

        // 상태만 있는 경우
        if ((name == null || name.isBlank()) && status != null) {
            return subRepository.findAllByStatus(status);
        }

        // 이름 + 상태 둘 다 있는 경우
        return subRepository.findAllByMember_NameAndStatus(orderSearch.getMemberName(), orderSearch.getOrderStatus());
    }
}
