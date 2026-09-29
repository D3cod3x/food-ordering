export interface Order {
  id: number;
  orderNumber: string;
  status: OrderStatus;
  totalPrice: number;
  orderDate: string;
  deliveryAddress: string;
  customerId: number;
  customerName: string;
  restaurantId: number;
  restaurantName: string;
  orderItems: OrderItem[];
}

export interface OrderItem {
  id: number;
  quantity: number;
  price: number;
  menuItemId: number;
  menuItemName: string;
}

export interface CreateOrderRequest {
  customerId: number;
  restaurantId: number;
  deliveryAddress: string;
  items: {
    menuItemId: number;
    quantity: number;
  }[];
}

export enum OrderStatus {
  PENDING = 'PENDING',
  CONFIRMED = 'CONFIRMED',
  PREPARING = 'PREPARING',
  OUT_FOR_DELIVERY = 'OUT_FOR_DELIVERY',
  DELIVERED = 'DELIVERED',
  CANCELLED = 'CANCELLED'
}
