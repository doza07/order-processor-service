--liquibase formatted sql
--changeset daniil:1

create table orders
(
    id             uuid primary key,
    customer_email varchar(255)   not null,
    customer_phone varchar(50),
    description    varchar(1024)  not null,
    amount         numeric(19, 2) not null,
    status         varchar(30)    not null,
    channel        varchar(20)    not null,
    created_at     timestamptz    not null default now()
);

comment on table orders is 'customer orders';
comment on column orders.id is 'order id';
comment on column orders.customer_email is 'customer email for notifications';
comment on column orders.customer_phone is 'customer phone for sms';
comment on column orders.description is 'order description';
comment on column orders.amount is 'total order amount';
comment on column orders.status is 'order status';
comment on column orders.channel is 'notification channel';
comment on column orders.created_at is 'creation timestamp';

create table audit_log
(
    id              uuid primary key,
    order_reference varchar(100),
    event_type      varchar(50) not null,
    details         text        not null,
    created_at      timestamptz not null default now()
);

comment on table audit_log is 'order processing audit logs';
comment on column audit_log.id is 'log entry id';
comment on column audit_log.order_reference is 'order reference id without fk';
comment on column audit_log.event_type is 'event type';
comment on column audit_log.details is 'event details or failure reason';
comment on column audit_log.created_at is 'event timestamp';

--rollback drop table orders;
--rollback drop table audit_log;