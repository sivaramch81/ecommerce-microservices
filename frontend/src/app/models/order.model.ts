export interface OrderItem {
  id?: number;
  productId: string;
  productName: string;
  price: number;
  quantity: number;
  subtotal?: number;
}

export interface Order {
  id?: number;
  userId: number;
  items: OrderItem[];
  totalAmount?: number;
  status?: string;
  shippingAddress: string;
  paymentMethod: string;
  createdAt?: Date;
  updatedAt?: Date;
}
