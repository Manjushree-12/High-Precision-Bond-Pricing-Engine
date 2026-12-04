--
-- PostgreSQL database dump
--

\restrict UWI4wtPw981RhcnWuh4rFiblcjAx0fGElS8pOC6xcJU3gwvi1fJ4EE64VwVcVRQ

-- Dumped from database version 18.7
-- Dumped by pg_dump version 18.7

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Data for Name: cash_flows; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (22, 5, 'COUPON', 400.000000, 'INE005A01036', '2026-07-01', 0.000000, 400.000000, '2026-07-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (23, 5, 'COUPON', 400.000000, 'INE005A01036', '2027-01-01', 0.000000, 400.000000, '2027-01-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (24, 5, 'COUPON', 400.000000, 'INE005A01036', '2027-07-01', 0.000000, 400.000000, '2027-07-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (25, 5, 'COUPON', 400.000000, 'INE005A01036', '2028-01-03', 0.000000, 400.000000, '2028-01-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (26, 5, 'COUPON', 400.000000, 'INE005A01036', '2028-07-03', 0.000000, 400.000000, '2028-07-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (27, 5, 'COUPON', 400.000000, 'INE005A01036', '2029-01-01', 0.000000, 400.000000, '2029-01-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (28, 5, 'COUPON', 400.000000, 'INE005A01036', '2029-07-02', 0.000000, 400.000000, '2029-07-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (29, 5, 'COUPON', 400.000000, 'INE005A01036', '2030-01-01', 0.000000, 400.000000, '2030-01-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (30, 5, 'COUPON', 400.000000, 'INE005A01036', '2030-07-01', 0.000000, 400.000000, '2030-07-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (31, 5, 'COUPON_AND_PRINCIPAL', 400.000000, 'INE005A01036', '2031-01-01', 10000.000000, 10400.000000, '2031-01-01');
INSERT INTO public.cash_flows (cash_flow_id, bond_id, cash_flow_type, coupon_amount, isin, payment_date, principal_amount, total_amount, contractual_date) VALUES (34, 6, 'PRINCIPAL', 0.000000, 'INE006A01036', '2031-01-01', 10000.000000, 10000.000000, '2031-01-01');


--
-- Name: cash_flows_cash_flow_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.cash_flows_cash_flow_id_seq', 34, true);


--
-- PostgreSQL database dump complete
--

\unrestrict UWI4wtPw981RhcnWuh4rFiblcjAx0fGElS8pOC6xcJU3gwvi1fJ4EE64VwVcVRQ
