# My Personal Project: Stock Portfolio Tracker

## General Overview
This is a stock portfoliio tracker that allows the user to track their investments with a variety of features. These include: 
- adding/updating stocks with # of shares, average cost and current price
- viewing their entire portfolio of stocks with # of shares and average cost paid for shares
- buying a number of stocks initially
- updating the number of shares purchased 
- sell any number of their holdings 

## Possible Calculation Features
This application targets beginner investors who don't know how to calculate various measures of performance. 
The portfolio tracker will contain methods that allows users to calculate: 
- total holding value 
- total portfolio value based on most recent prices
- unrealized profits and lossess
- the top positive or negative mover of all time

## Area of Interest 
I'm aiming to pursue a career within finance and computer science and I've also recently been getting into investments myself so I think it would be very interesting to try and build something that others can use to start getting into investing. 

## User Stories 
- As a user, I want to add a new stock to my portfolio by entering the ticker, current price (purchase price), and number of shares so I can start tracking it.
- As a user, I want to view my entire portfolio with the number of shares and average cost for each holding. 
- As a user, I want to buy additional shares of a stock at a new price so the average cost per share updates automatically.
- As a user, I want to be able to sell any number of shares from my portfolio and have the total gains/losses returned to me. 
- As a user, I want to be able to view the unrealized profits or losses for a certain holding at this point in time. 
- As a user, I want to be able to identify the top positive or negative movers so I can view the top performers. 
- As a user, I want to be able to save my portfolio to file (if I so choose). 
- As a user, I want to be able to load my portfolio from pile (if I so choose).

## Instructions for End User
- You can view the holdings that have been added to the portfolio by clicking the "Show All Holdings" button
- You can add a new holding by clicking the "Add New Holding" button and filling in the required fields
- You can view the top mover in your portfolio by clicking the "Show Top Mover" button
- You can locate my visual component by running PortfolioAppUI and seeing the splash screen
- You can save the state of my application by clicking the "Save" button
- YOu can load the state of my application by clicking the "Load button

## Phase 4: Task 2
New Portfolio Created
Thu Nov 27 22:27:16 PST 2025
Created holding for TSLAwith100 shares @ 90.0
Thu Nov 27 22:27:16 PST 2025
Opened new position in TSLA with 100 shares at price 90.0
Thu Nov 27 22:28:34 PST 2025
Created holding for CDIwith100 shares @ 583.0
Thu Nov 27 22:28:34 PST 2025
Opened new position in CDI with 100 shares at price 583.0
Thu Nov 27 22:29:07 PST 2025
Created holding for BMOwith90 shares @ 175.99
Thu Nov 27 22:29:07 PST 2025
Opened new position in BMO with 90 shares at price 175.99
Thu Nov 27 22:29:19 PST 2025
Bought 87 shares ofBMO at price 140.21. Previous shares: 90, New shares: 177. Previous average cost: 175.99, New average cost: 158.40322033898306
Thu Nov 27 22:29:19 PST 2025
Purchased an additional 87 shares of BMO at price140.21
Thu Nov 27 22:29:44 PST 2025
Viewed top mover: BMO
Thu Nov 27 22:29:58 PST 2025
Bought 73 shares ofCDI at price 500.0. Previous shares: 100, New shares: 173. Previous average cost: 583.0, New average cost: 547.9768786127167
Thu Nov 27 22:29:58 PST 2025
Purchased an additional 73 shares of CDI at price500.0
Thu Nov 27 22:30:07 PST 2025
Bought 90 shares ofTSLA at price 900.0. Previous shares: 100, New shares: 190. Previous average cost: 90.0, New average cost: 473.6842105263158
Thu Nov 27 22:30:07 PST 2025
Purchased an additional 90 shares of TSLA at price900.0
Thu Nov 27 22:30:08 PST 2025
Viewed top mover: TSLA

## Phase 4: Task 3
If I had more time to work on this Project, I would try to make it more similar to the real world by introducing an abstract class called Asset that's extended by classes representing the real types of securities in the world, including Bonds, ETFs and Futures. Each subclass would encapsulate its own valuation rules, yield or coupon calculations, and risk characteristics, while the portfolio would operate on the more general Asset abstraction instead of a specific Stock type.

This change would increase complexity, since the methods and calculations for each asset type would diverge and become more domain-specific (for example, bond pricing and duration vs. equity price movements). However, it would also make the design more scalable and realistic. In other words, the design would move closer to a flexible, production-style portfolio system instead of a single-asset demo. Structurally, I would refactor it by changing up the responsibilities between the classes and making it have better coupling overall. For instance, having done Task 2 and Task 3 in a row, the UI and the persistance classes are now very coupled, with PortfolioAppUI directly connecting with JsonWriter and JsonReader. I think a better design to lower coupling would be to introduce a class like PortfolioManager which can be the line of communication between PortfolioAppUI and the JsonReader/JsonWriter. 

