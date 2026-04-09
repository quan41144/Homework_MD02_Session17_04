create table products(
	id serial primary key,
	name varchar(255) not null,
	price numeric(10,2) not null
);
create table customers(
	id serial primary key,
	name varchar(255) not null,
	email varchar(255) unique
);
create table orders(
	id serial primary key,
	customer_id int references customers(id),
	order_date date not null,
	total_amount numeric(10,2) not null
);
create or replace function addProduct(
	p_name varchar,
	p_price numeric
)
returns void
language plpgsql
as $$
begin
	if exists (select 1 from products where name = p_name) then
		raise exception 'Đã tồn tại sản phẩm có tên %', p_name;
	end if;
	insert into products(name, price) values (p_name, p_price);
end;
$$;

create or replace procedure updateCustomer(
	p_id int,
	p_name varchar,
	p_email varchar
)
language plpgsql
as $$
begin
	update customers set name = p_name, email = p_email where id = p_id;
	if not found then
		raise exception 'Không tìm thấy khách hàng có id %', p_id;
	end if;
end;
$$;

create or replace procedure createOrder(
	p_customer_id int,
	p_order_date date,
	p_total_amount numeric
)
language plpgsql
as $$
begin
	if not exists (select 1 from customers where id = p_customer_id) then
		raise exception 'Khách hàng có ID % không tồn tại!', p_customer_id;
	end if;
	insert into orders(customer_id, order_date, total_amount) values (p_customer_id, p_order_date, p_total_amount);
end;
$$;

create or replace function listAllOrders()
returns table (
	customer_name varchar,
	order_date date,
	total_amount numeric
)
language plpgsql
as $$
begin
	return query
	select c.name, o.order_date, o.total_amount
	from orders o
	join customers c on c.id = o.customer_id
	order by c.name;
end;
$$;

create or replace function getOrdersByCustomer(
	p_id int
)
returns table (
	order_id int,
	order_date date,
	total_amount numeric
)
language plpgsql
as $$
begin
	return query
	select o.id, o.order_date, o.total_amount from orders o where customer_id = p_id;
end;
$$;
insert into customers(name, email) values
	('Quan', 'quan41144@gmail.com'),
	('Van', 'van41144@gmail.com');
select * from customers;