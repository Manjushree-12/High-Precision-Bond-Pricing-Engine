--
-- PostgreSQL database dump
--

\restrict uyQdtsmUDTmMpi8UA21ss56j3zV8dOjQVJ0Y0xnADjpOQMmDyszkOFCCohFFc1m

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
-- Data for Name: bonds; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.bonds (bond_id, bond_type, currency, face_value, isin, issue_date, issuer_name, maturity_date, status, coupon_rate, coupon_frequency) VALUES (2, 'GOVERNMENT', 'INR', 10000.000000, 'INE002A01036', '2026-01-01', 'Government of India', '2031-01-01', 'MATURED', NULL, NULL);
INSERT INTO public.bonds (bond_id, bond_type, currency, face_value, isin, issue_date, issuer_name, maturity_date, status, coupon_rate, coupon_frequency) VALUES (3, 'CORPORATE', 'INR', 5000.000000, 'INE003A01036', '2026-01-01', 'Test Corporate Ltd', '2031-01-01', 'INACTIVE', NULL, NULL);
INSERT INTO public.bonds (bond_id, bond_type, currency, face_value, isin, issue_date, issuer_name, maturity_date, status, coupon_rate, coupon_frequency) VALUES (4, 'CORPORATE', 'INR', 10000.000000, 'INE004A01036', '2026-01-01', 'Test Corporate Ltd', '2031-01-01', 'ACTIVE', 8.0000, NULL);
INSERT INTO public.bonds (bond_id, bond_type, currency, face_value, isin, issue_date, issuer_name, maturity_date, status, coupon_rate, coupon_frequency) VALUES (5, 'CORPORATE', 'INR', 10000.000000, 'INE005A01036', '2026-01-01', 'Test Corporate Ltd', '2031-01-01', 'ACTIVE', 8.0000, 'SEMI_ANNUAL');
INSERT INTO public.bonds (bond_id, bond_type, currency, face_value, isin, issue_date, issuer_name, maturity_date, status, coupon_rate, coupon_frequency) VALUES (6, 'ZERO_COUPON', 'INR', 10000.000000, 'INE006A01036', '2026-01-01', 'Test Zero Coupon Ltd', '2031-01-01', 'ACTIVE', 0.0000, NULL);
INSERT INTO public.bonds (bond_id, bond_type, currency, face_value, isin, issue_date, issuer_name, maturity_date, status, coupon_rate, coupon_frequency) VALUES (7, 'CORPORATE', 'INR', 10000.000000, 'INE007A01036', '2026-01-01', 'Test Corporate Ltd', '2031-01-01', 'ACTIVE', 8.0000, NULL);


--
-- Name: bonds_bond_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.bonds_bond_id_seq', 7, true);


--
-- PostgreSQL database dump complete
--

\unrestrict uyQdtsmUDTmMpi8UA21ss56j3zV8dOjQVJ0Y0xnADjpOQMmDyszkOFCCohFFc1m
